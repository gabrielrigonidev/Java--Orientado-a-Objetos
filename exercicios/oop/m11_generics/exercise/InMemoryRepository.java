package oop.m11_generics.exercise;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Exercício 11.2 — Repositório genérico em memória
 *
 * Funciona para QUALQUER tipo que implemente Entity (T extends Entity).
 * É a mesma ideia do JpaRepository<T, ID> do Spring Data, numa versão de brinquedo.
 *
 * - save(entity): guarda. Se já existe um com o mesmo id, substitui. Devolve o próprio entity.
 * - findById(id): Optional com o entity, ou Optional.empty() se não existe.
 * - findAll(): todos, na ordem em que foram salvos pela primeira vez.
 * - deleteById(id): remove. Devolve true se existia.
 * - count(): quantos estão guardados.
 *
 * Dica: LinkedHashMap<Long, T> mantém a ordem de inserção e acha por chave rápido.
 *
 * Teste: testes/oop/m11_generics/exercise/InMemoryRepositoryTest.java
 */
public class InMemoryRepository<T extends Entity> {

    private final Map<Long, T> storage = new LinkedHashMap<>();

    public T save(T entity) {
        // TODO
        throw new UnsupportedOperationException("TODO: InMemoryRepository.save()");
    }

    public Optional<T> findById(long id) {
        // TODO: dica: Optional.ofNullable(valorQuePodeSerNull)
        throw new UnsupportedOperationException("TODO: InMemoryRepository.findById()");
    }

    public List<T> findAll() {
        // TODO
        throw new UnsupportedOperationException("TODO: InMemoryRepository.findAll()");
    }

    public boolean deleteById(long id) {
        // TODO
        throw new UnsupportedOperationException("TODO: InMemoryRepository.deleteById()");
    }

    public int count() {
        // TODO
        throw new UnsupportedOperationException("TODO: InMemoryRepository.count()");
    }
}
