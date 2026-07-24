package no.kvok.airlinemanagementsim.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.time.LocalDate;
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
                currentValue.setLength(0);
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
     * Temporary method to just return null when encountering an empty string,
     * as of now, only needed due to incomplete development milestones file.
     * @param part the part of the csv line to parse
     * @return either a LocalDate, or null, depending on if the string is empty.
     */
    public static LocalDate parseDate(String part){
        if (part.isEmpty()){
            return null;
        }
        else return LocalDate.parse(part);
    }


    /**
     * Performs an action on the String provided by reading the supplied file.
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

}
