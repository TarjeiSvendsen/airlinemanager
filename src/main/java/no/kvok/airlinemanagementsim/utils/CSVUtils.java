package no.kvok.airlinemanagementsim.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class CSVUtils {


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
     * Performs an action on the String provided by reading the supplied file
     * @param file the supplied csv file
     * @param action the action to perform on the string, most likely has to processed by {@link  CSVUtils#parseLine} first.
     */
    public static void performAction(File file, Consumer<String> action){
        try{
            BufferedReader reader = new BufferedReader(new FileReader(file));
            Stream<String> lines = reader.lines().skip(1);
            lines.forEach(action);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
