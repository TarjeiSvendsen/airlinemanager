package no.kvok.airlinemanagementsim.utils.common;

import no.kvok.airlinemanagementsim.utils.CommonFileUtils;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class CommonFileUtilTests {

    @Test
    void makeSureEmptyStringsAreCorrectlyHandledWhenParsingDate(){
        assertNull(CommonFileUtils.parseDate(""));
    }
    @Test
    void makeSureACorrectDateIsReturned(){
        LocalDate testDate = LocalDate.of(2000,5,17);
        assertEquals(testDate.toString(),CommonFileUtils.parseDate("2000-05-17").toString());
    }
}
