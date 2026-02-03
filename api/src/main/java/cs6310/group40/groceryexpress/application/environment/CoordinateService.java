package cs6310.group40.groceryexpress.application.environment;

import cs6310.group40.groceryexpress.crosscutting.Utilities;
import org.springframework.stereotype.Component;

import java.util.AbstractMap;


@Component
public class CoordinateService {
    private static final int MIN = 1;
    private static final int MAX = 10;
    public AbstractMap.SimpleImmutableEntry<Integer, Integer> getNextCoordinates() {
        final var x = Utilities.getRandomIntegerInRange(MIN, MAX);
        final var y = Utilities.getRandomIntegerInRange(MIN, MAX);

        return new AbstractMap.SimpleImmutableEntry<>(x, y);
    }
}
