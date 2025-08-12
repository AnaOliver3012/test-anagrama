package com.test.abc.domain.service;

import com.test.abc.domain.repository.AnagramRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class AnagramServiceTest {

    private AnagramService anagramService;

    @BeforeEach
    void setUp() {
        AnagramRepository anagramRepository = mock(AnagramRepository.class);
        anagramService = new AnagramService(anagramRepository);
    }

    @Test
    void testGenerateAnagrams_ValidInput() {
        String input = "abc";
        List<String> anagrams = anagramService.generateAnagrams(input);

        assertNotNull(anagrams);
        assertEquals(6, anagrams.size());
        assertTrue(anagrams.contains("abc"));
        assertTrue(anagrams.contains("acb"));
        assertTrue(anagrams.contains("bac"));
        assertTrue(anagrams.contains("bca"));
        assertTrue(anagrams.contains("cab"));
        assertTrue(anagrams.contains("cba"));
    }

    @Test
    void testGenerateAnagrams_NullInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            anagramService.generateAnagrams(null);
        });
        assertEquals("A entrada não pode ser nula ou vazia.", exception.getMessage());
    }

    @Test
    void testGenerateAnagrams_EmptyInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            anagramService.generateAnagrams("");
        });
        assertEquals("A entrada não pode ser nula ou vazia.", exception.getMessage());
    }

    @Test
    void testGenerateAnagrams_InvalidCharacters() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            anagramService.generateAnagrams("123");
        });
        assertEquals("A entrada deve conter apenas letras.", exception.getMessage());
    }

    @Test
    void testGenerateAnagrams_InvalidLetters() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            anagramService.generateAnagrams("abcd");
        });
        assertEquals("A entrada deve conter apenas as letras 'a', 'b' ou 'c'.", exception.getMessage());
    }
}