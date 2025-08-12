package com.test.abc.domain.port;

import java.util.List;

/**
 * Interface de serviço para geração de anagramas.
 * Define o contrato para a camada de serviço.
 */
public interface AnagramServicePort {

    /**
     * Gera todos os possíveis anagramas para a string de entrada.
     *
     * @param input a string de entrada
     * @return uma lista de anagramas gerados
     */
    List<String> generateAnagrams(String input);
}