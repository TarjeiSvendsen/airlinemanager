package no.kvok.airlinemanagementsim.utils.csv;

import no.kvok.airlinemanagementsim.utils.CSVUtils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.time.LocalDate;


public class CSVUtilTests {
    static File file = new File("src/test/java/no/kvok/airlinemanagementsim/utils/csv/test.csv");

    @Test
    void makeSureEmptyStringsAreCorrectlyHandledWhenParsingDate(){
        assertNull(CSVUtils.parseDate(""));
    }
    @Test
    void makeSureACorrectDateIsReturned(){
        LocalDate testDate = LocalDate.of(2000,5,17);
        assertEquals(testDate.toString(),CSVUtils.parseDate("2000-05-17").toString());
    }


    @Test
    void makeSureGetHeadersReturnCorrectIndex(){
        assertEquals(1, CSVUtils.getColumnIndex(file,"test_column"));
    }

    @Test
    void makeSureGetIndexReturnsCorrectHeader(){
        assertEquals("test_column", CSVUtils.getColumnHeaderIndexes(file).get(1));
    }


}
