package no.kvok.airlinemanagementsim.utils.csv;

import no.kvok.airlinemanagementsim.utils.CSVUtils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.util.List;
import java.util.Map;

public class CSVUtilTests {
    static File file = new File("src/test/java/no/kvok/airlinemanagementsim/utils/csv/test.csv");

    @Test
    void makeSureGetHeadersReturnCorrectIndex(){
        assertEquals(1, CSVUtils.getColumnIndex(file,"test_column"));
    }

    @Test
    void makeSureGetIndexReturnsCorrectHeader(){
        assertEquals("test_column", CSVUtils.getColumnHeaderIndexes(file).get(1));
    }

    @Test
    void makeSureHeadersDoNotCauseFirstRowOfValuesToBeSkipped(){
        assertEquals("2",CSVUtils.getColumnsAndValues(file).get("hello").getFirst());
    }

    @Test
    void makeSureHeadersAndValuesAreCorrectlyPreserved(){
        Map<String, List<String>> mapRepresentation = CSVUtils.getColumnsAndValues(file);
        assertEquals("Not",mapRepresentation.get("test_column").get(1));
    }
}
