package cs6310.group40.groceryexpress.domain;

public final class Battery {
    private final int dayChargingRate;
    private final int eveningChargingRate;
    private final int nightChargingRate;
    private final int morningChargingRate;
    private final int dischargeRate;
    private final int capacity;
    private int currentCharge;

    public Battery(final int dayChargingRate,
                   final int eveningChargingRate,
                   final int nightChargingRate,
                   final int morningChargingRate,
                   final int dischargeRate,
                   final int capacity) {
        this.dayChargingRate = dayChargingRate;
        this.eveningChargingRate = eveningChargingRate;
        this.nightChargingRate = nightChargingRate;
        this.morningChargingRate = morningChargingRate;
        this.dischargeRate = dischargeRate;
        this.capacity = capacity;
        currentCharge = capacity;
    }

    public void increaseBatteryCharge(final int amount) {
        final var finalAmount = currentCharge + amount;
        currentCharge = Math.min(finalAmount, capacity);
    }

    public void decreaseBatteryCharge(final int amount) {
        final var finalAmount = currentCharge - amount;
        currentCharge = Math.max(finalAmount, 0);
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentCharge() {
        return currentCharge;
    }

    public int getDayChargingRate() {
        return dayChargingRate;
    }

    public int getEveningChargingRate() {
        return eveningChargingRate;
    }

    public int getNightChargingRate() {
        return nightChargingRate;
    }

    public int getMorningChargingRate() {
        return morningChargingRate;
    }

    public int getDischargeRate() {
        return dischargeRate;
    }

    @Override
    public String toString() {
        return "Battery{" +
                "dayCharging=" +
                dayChargingRate +
                ", eveningCharging=" +
                eveningChargingRate +
                ", nightCharging=" +
                nightChargingRate +
                ", morningCharging=" +
                morningChargingRate +
                ", reduction=" +
                dischargeRate +
                ", capacity=" +
                capacity +
                ", currentCharge=" +
                currentCharge +
                '}';
    }
}
