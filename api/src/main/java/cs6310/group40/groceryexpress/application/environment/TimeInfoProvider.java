package cs6310.group40.groceryexpress.application.environment;

import org.springframework.stereotype.Component;

@Component
public class TimeInfoProvider {
    private int totalHoursSinceStart;

    public void advanceHours(final int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Hours amount must be a greater than 0");
        }

        totalHoursSinceStart += amount;
    }

    public TimeInfo getInfo() {
        final var hourOfDay = totalHoursSinceStart % 24;
        final var totalDaysSinceStart = Math.floorDiv(totalHoursSinceStart, 24);
        final PartOfDay partOfDay;

        if (hourOfDay >= 12 && hourOfDay < 17) {
            partOfDay = PartOfDay.DAY;
        } else if (hourOfDay >= 17 && hourOfDay < 21) {
            partOfDay = PartOfDay.EVENING;
        } else if (hourOfDay >= 21 || hourOfDay < 7) {
            partOfDay = PartOfDay.NIGHT;
        } else {
            partOfDay = PartOfDay.MORNING;
        }

        return new TimeInfo(totalDaysSinceStart, hourOfDay, partOfDay);
    }
}

