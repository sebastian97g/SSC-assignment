package org.example.ssc.service;

import org.example.ssc.assignment.service.RleService;
import org.junit.jupiter.api.Test;

import static org.example.ssc.assignment.constants.RleConstants.INVALID_INPUT;
import static org.junit.jupiter.api.Assertions.*;

class RleServiceTest {

    private final RleService rleService = new RleService();

    @Test
    void encode_shouldReturnCorrectRle_forSimpleInput() {
        String input = "aaabbc";

        String result = rleService.encode(input);

        assertEquals("a3b2c1", result);
    }

    @Test
    void encode_shouldBeCaseInsensitive() {
        String input = "AAAbB";

        String result = rleService.encode(input);

        assertEquals("a3b2", result);
    }

    @Test
    void encode_shouldHandleSingleCharacters() {
        String input = "abc";

        String result = rleService.encode(input);

        assertEquals("a1b1c1", result);
    }

    @Test
    void encode_shouldThrowException_forNonAlphabeticInput() {
        String input = "abc123";

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> rleService.encode(input)
        );

        assertEquals(INVALID_INPUT, ex.getMessage());
    }

    @Test
    void encode_shouldThrowException_forEmptyString() {
        assertThrows(
                IllegalArgumentException.class,
                () -> rleService.encode("")
        );
    }

    @Test
    void encode_shouldHandleSingleChar() {
        assertEquals("a1", rleService.encode("a"));
    }

}
