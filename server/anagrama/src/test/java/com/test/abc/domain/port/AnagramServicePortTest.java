package com.test.abc.domain.port;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AnagramServicePortTest {

    private AnagramServicePort anagramServicePort;

    @BeforeEach
    void setUp() {
        anagramServicePort = mock(AnagramServicePort.class);
    }

    @Test
    void testGenerateAnagrams() {
        String input = "abc";
        List<String> expectedAnagrams = List.of("abc", "acb", "bac", "bca", "cab", "cba");

        when(anagramServicePort.generateAnagrams(input)).thenReturn(expectedAnagrams);

        List<String> result = anagramServicePort.generateAnagrams(input);

        assertNotNull(result);
        assertEquals(expectedAnagrams.size(), result.size());
        assertTrue(result.containsAll(expectedAnagrams));
        verify(anagramServicePort, times(1)).generateAnagrams(input);
    }
}