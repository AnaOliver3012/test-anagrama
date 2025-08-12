package com.test.abc.domain.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.List;

/**
 * Entidade que representa um Anagrama.
 * Esta classe é mapeada para a tabela "anagram" no banco de dados e contém a palavra original
 * e sua lista correspondente de anagramas.
 */
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity(name = "anagram")
public class Anagram {

        /**
         * Identificador único para a entidade Anagram.
         * Este campo é gerado automaticamente.
         */
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        /**
         * A palavra original para a qual os anagramas são gerados.
         */
        private String originalWord;

        /**
         * Uma coleção de anagramas gerados a partir da palavra original.
         */
        @ElementCollection
        private List<String> anagrams;

}