package cs6310.group40.groceryexpress.crosscutting;

import cs6310.group40.groceryexpress.application.common.CommandResult;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Random;
import java.util.SortedMap;
import java.util.function.Function;

public class Utilities {
    public static <T> String composeStringFromList(
            final List<T> collection,
            final Function<T, String> lineBuilder) {
        final var builder = new StringBuilder();
        final var count = collection.size();

        for (var i = 0; i < count; i++) {
            final var item = collection.get(i);
            var line = lineBuilder.apply(item);
            if (i < count - 1) {
                line += "\n";
            }

            builder.append(line);
        }

        return builder.toString();
    }

    public static <K, T> String composeStringFromMap(
            final SortedMap<K, T> map,
            final Function<T, String> lineBuilder) {
        final var values = map.values().stream().toList();
        return Utilities.composeStringFromList(values, lineBuilder);
    }

    public static int getRandomIntegerInRange(final int min, final int max) {
        return min + new Random().nextInt(max - min + 1);
    }

    public static ResponseEntity<String> commandResultToResponse(final CommandResult commandResult){
        final var message = commandResult.getMessage();
        return commandResult.isError()
                ? ResponseEntity.status(500).body(message)
                : ResponseEntity.status(200).body(message);
    }
}
