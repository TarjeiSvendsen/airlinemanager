package no.kvok.airlinemanagementsim.utils;

import java.time.LocalDate;

public class CommonFileUtils {


    /**
     * Temporary method to just return null when encountering an empty string,
     * as of now, only needed due to incomplete development milestones part.
     * @param part the line containing the date to parse
     * @return either a LocalDate, or null, depending on if the string is empty.
     */
    public static LocalDate parseDate(String part){
        if (part.isEmpty()){
            return null;
        }
        else return LocalDate.parse(part);
    }
}
