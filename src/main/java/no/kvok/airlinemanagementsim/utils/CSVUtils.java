package no.kvok.airlinemanagementsim.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * Utility class to gather commonly used methods for CSV files.
 * Some are possibly a bit overkill, but fun to write...
 */
public class CSVUtils {


    /**
     * Parses the supplied line, and splits it by ","
     * @param line the line to parse.
     * @return a list of strings.
     */
    public static List<String> parseLine(String line) {
        List<String> values = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder currentValue = new StringBuilder();

        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                values.add(currentValue.toString());
                currentValue = new StringBuilder();
            } else {
                currentValue.append(c);
            }
        }
        values.add(currentValue.toString());
        return values;
    }

    /**
     * Gets the index of the specified named column in the csv file to reduce reliance on magic numbers.
     * @param file the csv file to get column names from, operates on the assumption that there are column names as the first line.
     * @param column the column name to get the index for.
     * @return the index of the specified named column.
     */
    public static int getColumnIndex(File file, String column){
        return getColumnIndexes(file).get(column);
    }

    /**
     * Similar to {@link CSVUtils#getColumnIndex(File, String)}, but more useful in the case of handling large files, or just for general optimization I guess.
     * @param file the csv file to get the columns from.
     * @return a map with the column name as keys, and the index as the value.
     */
    public static Map<String, Integer> getColumnIndexes(File file){
        try( BufferedReader reader = new BufferedReader(new FileReader(file))){
            String columns = reader.readLine();
            return getColumnIndexesFromHeader(columns);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Similar to {@link CSVUtils#getColumnIndex(File, String)}, but more useful in the case of handling large files,
     * (and in this case, when the file already has been loaded),
     * or just for general optimization I guess.
     * @param columns the header of the csv file.
     * @return a map with the column name as keys, and the index as the value.
     */
    public static Map<String, Integer> getColumnIndexesFromHeader(String columns){
            String[] columnsSplit = columns.split(",");
            Map<String,Integer> columnKeys = new HashMap<>(columnsSplit.length);
            for (int i = 0; i < columnsSplit.length; i++) {
                columnKeys.put(columnsSplit[i],i);
            }
            return columnKeys;
    }

    /**
     * Similar to {@link CSVUtils#getColumnIndexesFromHeader(String)}}, but allows the column headers to be fetched by index instead.
     * @param file the csv file
     * @return a map with the column index as keys, and the name as the value.
     */
    public static Map<Integer,String> getColumnHeaderIndexes(File file){
        try( BufferedReader reader = new BufferedReader(new FileReader(file))){
            String columns = reader.readLine();
            return getColumnHeaderIndexes(columns);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * Similar to {@link CSVUtils#getColumnIndexesFromHeader(String)}}, but allows the column headers to be fetched by index instead.
     * @param columns the header of the csv file.
     * @return a map with the column index as keys, and the name as the value.
     */
    public static Map<Integer,String> getColumnHeaderIndexes(String columns){
        String[] columnsSplit = columns.split(",");
        Map<Integer,String> columnKeys = new HashMap<>(columnsSplit.length);
        for (int i = 0; i < columnsSplit.length; i++) {
            columnKeys.put(i,columnsSplit[i]);
        }
        return columnKeys;
    }



    /**
     * Performs an action on the String provided by reading the supplied file
     * @param file the supplied csv file
     * @param action the action to perform on the string, most likely has to processed by {@link  CSVUtils#parseLine} first.
     */
    public static void performAction(File file, Consumer<String> action){
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            Stream<String> lines = reader.lines().skip(1);
            lines.forEach(action);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * Gets the columns and values from a csv file, and represents them in a map of headers, with a list of values corresponding to each.
     * @param file the csv file to read.
     * @return a Map containing the header column as a key, and a list of columns as values (not necessarily strings though, so these have to be parsed).
     */
    public static Map<String,List<String>> getColumnsAndValues(File file){
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            Map<Integer,String> columnIndexes = getColumnHeaderIndexes(reader.readLine());
            Map<String,List<String>> resultMap = new HashMap<>();

            Stream<String> lines = reader.lines();

            for (int columnIndex: columnIndexes.keySet()){
                resultMap.put(columnIndexes.get(columnIndex),new ArrayList<>());
            }

            lines.forEach((line)->{
                List<String> parsedLines = parseLine(line);
                for (int i = 0; i < parsedLines.size(); i++) {
                    // This is fucking cursed, not sure this method is something I want to use after all, lol.
                    resultMap.get(columnIndexes.get(i)).add(parsedLines.get(i));
                }
            });
            return resultMap;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
