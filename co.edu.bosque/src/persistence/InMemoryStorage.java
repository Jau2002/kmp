package persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryStorage<T> {
    private final Map<Long, T> storage;
    private Long currentId;

    public InMemoryStorage() {
        this.storage = new ConcurrentHashMap<>();
        this.currentId = 1L;
    }

    public synchronized Long generateId() {
        return currentId++;
    }

    public void save(Long id, T entity) {
        storage.put(id, entity);
    }

    public Optional<T> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void delete(Long id) {
        storage.remove(id);
    }

    public boolean exists(Long id) {
        return storage.containsKey(id);
    }

    public void clear() {
        storage.clear();
    }

    public int size() {
        return storage.size();
    }

    protected Map<Long, T> getStorage() {
        return storage;
    }
}
