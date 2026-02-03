package cs6310.group40.groceryexpress.application.pilots;

import cs6310.group40.groceryexpress.domain.Pilot;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

@Component
public class PilotRepository {
    private final SortedMap<String, Pilot> collection;

    public PilotRepository() {
        collection = new TreeMap<>();
    }

    public boolean existsByAccount(final String account) {
        if (account == null || account.isEmpty()) {
            throw new IllegalArgumentException("Account must not be null or empty");
        }

        return collection.containsKey(account);
    }

    public boolean existsByLicenseId(final String licenseId) {
        if (licenseId == null || licenseId.isEmpty()) {
            throw new IllegalArgumentException("License Id must not be null or empty");
        }

        return collection.keySet()
                .stream()
                .anyMatch(pilotID -> collection.get(pilotID).getLicenseID().equals(licenseId));
    }

    public Pilot findByName(final String name) {
        return collection.get(name);
    }

    public void add(final String name, final Pilot pilot) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or empty");
        }

        if (pilot == null) {
            throw new IllegalArgumentException("Pilot must not be null");
        }

        collection.put(name, pilot);
    }

    public List<Pilot> getAll() {
        return collection.values().stream().toList();
    }

    public Pilot getByDroneId(final int droneId) {
        return collection.keySet()
                .stream()
                .filter(key -> collection.get(key).getDroneID() == droneId)
                .findFirst()
                .map(collection::get).get();
    }

    public Pilot getByAccount(final String account) {
        if (account == null || account.isEmpty()) {
            throw new IllegalArgumentException("Account must not be null or empty");
        }

        return collection.get(account);
    }

    public void reset(){
        collection.clear();
    }
}
