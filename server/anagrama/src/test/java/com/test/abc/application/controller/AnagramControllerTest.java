package com.test.abc.application.controller;

import com.test.abc.domain.port.AnagramServicePort;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AnagramController.class)
class AnagramControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AnagramServicePort anagramServicePort;

    @Test
    void testGetAnagrams() throws Exception {
        String input = "abc";
        List<String> expectedAnagrams = List.of("abc", "acb", "bac", "bca", "cab", "cba");

        when(anagramServicePort.generateAnagrams(input)).thenReturn(expectedAnagrams);

        mockMvc.perform(get("/api/v1/anagrams")
                        .param("input", input))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(expectedAnagrams.size()))
                .andExpect(jsonPath("$[0]").value("abc"))
                .andExpect(jsonPath("$[1]").value("acb"));
    }
}