package cs6310.group40.groceryexpress.application.customers;

import cs6310.group40.groceryexpress.domain.Customer;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

@Component
public class CustomerRepository {
    private final SortedMap<String, Customer> collection;

    public CustomerRepository() {
        collection = new TreeMap<>();
    }

    public boolean existsByAccount(final String account) {
        if (account == null || account.isEmpty()) {
            throw new IllegalArgumentException("Account must not be null or empty");
        }

        return collection.containsKey(account);
    }

    public Customer findByAccount(final String account) {
        return collection.get(account);
    }

    public void add(final String account, final Customer customer) {
        if (account == null || account.isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or empty");
        }

        if (customer == null) {
            throw new IllegalArgumentException("Customer must not be null");
        }

        collection.put(account, customer);
    }

    public List<Customer> getAll() {
        return collection.values().stream().toList();
    }

    public void reset() {
        collection.clear();
    }
}
