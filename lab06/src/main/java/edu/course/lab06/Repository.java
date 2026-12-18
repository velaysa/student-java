package edu.course.lab06;

import java.util.*;

public class Repository<ID, T> {

    private final Map<ID, T> storage = new LinkedHashMap<>();

    public void save(ID id, T value) {
        storage.put(id, value);
    }

    public T findById(ID id) {
        return storage.get(id);
    }

    public void delete(ID id) {
        storage.remove(id);
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public int size() {
        return storage.size();
    }
}