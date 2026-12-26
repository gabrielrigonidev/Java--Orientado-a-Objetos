package oop.m11_generics.exercise;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Solução do exercício 11.2. */
public class InMemoryRepository<T extends Entity> {

    private final Map<Long, T> storage = new LinkedHashMap<>();

    public T save(T entity) {
        storage.put(entity.id(), entity);   // put em chave existente substitui e mantém a posição
        return entity;
    }

    public Optional<T> findById(long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<T> findAll() {
        return List.copyOf(storage.values());
    }

    public boolean deleteById(long id) {
        return storage.remove(id) != null;
    }

    public int count() {
        return storage.size();
    }
}
