package com.test.abc.application.controller;

import com.test.abc.domain.port.AnagramServicePort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller responsável por expor endpoints relacionados à geração de anagramas.
 * Esta classe utiliza a camada de serviço para processar as requisições.
 */
@RestController
@RequestMapping("/api/v1/anagrams")
public class AnagramController {

    private final AnagramServicePort anagramServicePort;

    /**
     * Construtor para injeção de dependência do serviço de anagramas.
     *
     * @param anagramServicePort a interface do serviço de anagramas
     */
    public AnagramController(AnagramServicePort anagramServicePort) {
        this.anagramServicePort = anagramServicePort;
    }

    /**
     * Endpoint para obter todos os anagramas possíveis de uma palavra de entrada.
     *
     * @param input a palavra de entrada para gerar anagramas
     * @return uma lista de anagramas gerados
     */
    @GetMapping
    public ResponseEntity<List<String>> getAnagrams(@RequestParam String input) {
        List<String> anagrams = anagramServicePort.generateAnagrams(input);
        return ResponseEntity.ok(anagrams);
    }
}