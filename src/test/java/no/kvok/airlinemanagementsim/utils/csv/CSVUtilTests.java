package no.kvok.airlinemanagementsim.utils.csv;

import no.kvok.airlinemanagementsim.utils.CSVUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;

public class CSVUtilTests {



    @Test
    void makeSureGetHeadersReturnCorrectIndex(){
        File file = new File("src/test/java/no/kvok/airlinemanagementsim/utils/csv/test.csv");
        Assertions.assertEquals(1, CSVUtils.getColumnIndex(file,"test_column"));
    }
}
