package cs6310.group40.groceryexpress.application.stores;

import cs6310.group40.groceryexpress.domain.Store;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

@Component
public class StoreRepository {
    private final SortedMap<String, Store> collection;

    public StoreRepository() {
        collection = new TreeMap<>();
    }

    public boolean existsByName(final String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or empty");
        }

        return collection.containsKey(name);
    }

    public Store findByName(final String name) {
        return collection.get(name);
    }

    public void add(final String name, final Store store) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or empty");
        }

        if (store == null) {
            throw new IllegalArgumentException("Store must not be null");
        }

        collection.put(name, store);
    }

    public List<Store> getAll() {
        return collection.values().stream().toList();
    }

    public void reset() {
        collection.clear();
    }
}
