package com.test.abc.domain.port;

import com.test.abc.domain.model.Anagram;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AnagramRepositoryPortTest {

    private AnagramRepositoryPort anagramRepositoryPort;

    @BeforeEach
    void setUp() {
        anagramRepositoryPort = mock(AnagramRepositoryPort.class);
    }

    @Test
    void testSave() {
        Anagram anagram = new Anagram(1L, "abc", List.of("cab"));
        when(anagramRepositoryPort.save(anagram)).thenReturn(anagram);

        Anagram savedAnagram = anagramRepositoryPort.save(anagram);

        assertNotNull(savedAnagram);
        assertEquals("abc", savedAnagram.getOriginalWord());
        assertEquals(List.of("cab"), savedAnagram.getAnagrams());
        verify(anagramRepositoryPort, times(1)).save(anagram);
    }

    @Test
    void testFindByOriginalWord_Found() {
        Anagram anagram = new Anagram(1L, "abc", List.of("cab"));
        when(anagramRepositoryPort.findByOriginalWord("abc")).thenReturn(Optional.of(anagram));

        Optional<Anagram> result = anagramRepositoryPort.findByOriginalWord("abc");

        assertTrue(result.isPresent());
        assertEquals("abc", result.get().getOriginalWord());
        assertEquals(List.of("cab"), result.get().getAnagrams());
        verify(anagramRepositoryPort, times(1)).findByOriginalWord("abc");
    }

    @Test
    void testFindByOriginalWord_NotFound() {
        when(anagramRepositoryPort.findByOriginalWord("xyz")).thenReturn(Optional.empty());

        Optional<Anagram> result = anagramRepositoryPort.findByOriginalWord("xyz");

        assertFalse(result.isPresent());
        verify(anagramRepositoryPort, times(1)).findByOriginalWord("xyz");
    }
}