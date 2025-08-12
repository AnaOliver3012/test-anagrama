package com.test.abc.domain.port;

import com.test.abc.domain.model.Anagram;

import java.util.Optional;

/**
 * Interface de porta para o repositório de Anagram.
 * Define o contrato para operações de repositório relacionadas às entidades Anagram.
 * Esta interface faz parte da Arquitetura Hexagonal, desacoplando a lógica de domínio
 * da camada de infraestrutura (por exemplo, implementação de banco de dados).
 */
public interface AnagramRepositoryPort {

    /**
     * Salva uma entidade Anagram no repositório.
     *
     * @param anagram a entidade Anagram a ser salva
     * @return a entidade Anagram salva
     */
    Anagram save(Anagram anagram);

    /**
     * Busca uma entidade Anagram pelo campo originalWord.
     *
     * @param originalWord a palavra original a ser buscada
     * @return um Optional contendo o Anagram, se encontrado, ou vazio caso contrário
     */
    Optional<Anagram> findByOriginalWord(String originalWord);
}