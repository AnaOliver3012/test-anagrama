package com.test.abc.domain.repository;

import com.test.abc.domain.model.Anagram;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositório para gerenciar entidades Anagram.
 * Extende JpaRepository para fornecer operações básicas de CRUD.
 */
@Repository
public interface AnagramRepository extends JpaRepository<Anagram, Long> {

    /**
     * Busca uma entidade Anagram pelo campo originalWord.
     *
     * @param originalWord a palavra original a ser buscada
     * @return um Optional contendo o Anagram, se encontrado, ou vazio caso contrário
     */
    Optional<Anagram> findByOriginalWord(String originalWord);
}