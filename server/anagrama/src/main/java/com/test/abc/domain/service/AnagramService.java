package com.test.abc.domain.service;

import com.test.abc.domain.repository.AnagramRepository;
import com.test.abc.domain.port.AnagramServicePort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Serviço responsável pela geração de anagramas e pela lógica de negócios associada.
 * Implementa a interface {@link com.test.abc.domain.port.AnagramServicePort}.
 */
@Service
public class AnagramService implements AnagramServicePort {

    private final AnagramRepository anagramRepository;

    /**
     * Construtor para injeção de dependência do repositório de anagramas.
     *
     * @param anagramRepository o repositório usado para acessar e persistir anagramas
     */
    public AnagramService(AnagramRepository anagramRepository) {
        this.anagramRepository = anagramRepository;
    }

    /**
     * Gera todos os anagramas possíveis para uma string de entrada.
     *
     * @param input a string de entrada para a qual os anagramas serão gerados
     * @return uma lista de anagramas gerados
     * @throws IllegalArgumentException se a entrada for nula, vazia, contiver caracteres não alfabéticos
     *                                  ou contiver caracteres diferentes de 'a', 'b' ou 'c'
     */
    @Override
    public List<String> generateAnagrams(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("A entrada não pode ser nula ou vazia.");
        }
        if (!input.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("A entrada deve conter apenas letras.");
        }
        if (!input.matches("[abc]+")) {
            throw new IllegalArgumentException("A entrada deve conter apenas as letras 'a', 'b' ou 'c'.");
        }

        List<String> result = new ArrayList<>();
        permute(input.toCharArray(), 0, result);
        return result;
    }

    /**
     * Método auxiliar para gerar permutações de um array de caracteres.
     *
     * @param arr    o array de caracteres a ser permutado
     * @param k      o índice atual para permutação
     * @param result a lista onde as permutações geradas serão armazenadas
     */
    private void permute(char[] arr, int k, List<String> result) {
        if (k == arr.length) {
            result.add(new String(arr));
            return;
        }

        for (int i = k; i < arr.length; i++) {
            swap(arr, k, i);
            permute(arr, k + 1, result);
            swap(arr, k, i);
        }
    }

    /**
     * Método auxiliar para trocar dois caracteres em um array de caracteres.
     *
     * @param arr o array de caracteres
     * @param i   o índice do primeiro caractere
     * @param j   o índice do segundo caractere
     */
    private void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}