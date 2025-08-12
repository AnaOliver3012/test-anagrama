package com.test.abc.domain.repository;

import com.test.abc.domain.model.Anagram;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AnagramRepositoryTest {

    @Autowired
    private AnagramRepository anagramRepository;

    @BeforeEach
    void setUp() {
        Anagram anagram = new Anagram();
        anagram.setOriginalWord("abc");
        anagram.setAnagrams(List.of("cab"));
        anagramRepository.save(anagram);
    }

    @Test
    void testFindByOriginalWord_Found() {
        Optional<Anagram> result = anagramRepository.findByOriginalWord("abc");
        assertTrue(result.isPresent());
        assertEquals("abc", result.get().getOriginalWord());
        assertEquals(List.of("cab"), result.get().getAnagrams());
    }

    @Test
    void testFindByOriginalWord_NotFound() {
        Optional<Anagram> result = anagramRepository.findByOriginalWord("xyz");
        assertFalse(result.isPresent());
    }
}