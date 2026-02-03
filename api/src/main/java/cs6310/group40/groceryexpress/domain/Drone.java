package cs6310.group40.groceryexpress.domain;

import cs6310.group40.groceryexpress.application.environment.PartOfDay;
import cs6310.group40.groceryexpress.application.environment.TimeInfo;

public class Drone {
    private final int totalCapacity;
    private final int droneID;
    private int remainingCapacity;
    private int numberOfOrders;
    private String flownBy;
    private final Battery battery;
    private boolean isFlying;

    private boolean isFlyingToStore;

    private boolean isFlyingToCustomer;

    private int distanceBetweenStoreAndCustomer;

    private int currentDistanceToStore;
    private int currentDistanceToCustomer;


    public Drone(final int droneID, final int totalCapacity, final Battery battery) {
        this.droneID = droneID;
        this.totalCapacity = totalCapacity;
        remainingCapacity = this.totalCapacity;
        this.battery = battery;
        distanceBetweenStoreAndCustomer = 0;
        currentDistanceToStore = 0;
        currentDistanceToCustomer = 0;
        numberOfOrders = 0;
    }


    public boolean isHeadingToStore() {
        return isFlyingToStore;
    }

    public void setHeadingToStore(final boolean flyingToStore) {
        isFlyingToStore = flyingToStore;
    }

    public boolean isHeadingToCustomer() {
        return isFlyingToCustomer;
    }

    public void setHeadingToCustomer(final boolean flyingToCustomer) {
        isFlyingToCustomer = flyingToCustomer;
    }

    public void resetForNewFlight() {
        isFlying = false;
        isFlyingToCustomer = false;
        isFlyingToStore = false;
        setDistanceToTravel(0);
        remainingCapacity = totalCapacity;
    }

    public void setDistanceToTravel(final int distance) {
        distanceBetweenStoreAndCustomer = distance;
        currentDistanceToStore = currentDistanceToCustomer = distanceBetweenStoreAndCustomer;
    }

    public void load(final int weight) {
        remainingCapacity -= weight;
    }

    public void unload(final int weight) {
        remainingCapacity += weight;
    }

    public boolean isAbleToLift(final int weight) {
        return remainingCapacity >= weight;
    }


    public boolean isAbleToFlyDistance(final int distance) {
        final var batteryAmountToReduce = distance * battery.getDischargeRate();
        return battery.getCapacity() >= batteryAmountToReduce;
    }


    /* checks the ability of the Drone to fly with the current charge */
    public boolean isCurrentlyChargedForDistance(final int distance) {
        return battery.getCurrentCharge() >= distance * battery.getDischargeRate();
    }

    public boolean isChargedToFlyToStore() {
        return battery.getCurrentCharge() >= distanceBetweenStoreAndCustomer * battery.getDischargeRate();
    }

    public boolean hasNoOrders() {
        return numberOfOrders == 0;
    }

    public boolean isFlying() {
        return isFlying;
    }

    public void setFlying(final boolean flying) {
        isFlying = flying;
    }

    public boolean hasPilot() {
        return flownBy != null;
    }

    public void addOrder() {
        numberOfOrders++;
    }

    public void deleteOrder() {
        numberOfOrders--;
    }

    public int getDroneID() {
        return droneID;
    }

    public int getNumberOfOrders() {
        return numberOfOrders;
    }

    public void setFlownBy(final String flownBy) {
        this.flownBy = flownBy;
    }

    @Override
    public String toString() {
        String result =
                "droneID:" + droneID +
                        ",total_cap:" + totalCapacity +
                        ",num_orders:" + numberOfOrders +
                        ",remaining_cap:" + remainingCapacity +
                        ",battery_charge:" + battery.getCurrentCharge();
        if (hasPilot()) {
            result += ",flown_by:" + flownBy;
        }
        return result;
    }

    /*
     * We can use the time of the day enum to decide which battery specs to use for charging;
     * Based on the 'isFlying' variable, we can decide whether we charge or reduce the batt. level;
     */
    public void updateBatteryCharge(final TimeInfo timeInfo, final int hoursAdvancement) {

        if (isFlying) {
            // one unit of distance takes one hour to travel. speed = 1 distance unit/hour
            final int traveledDistance = hoursAdvancement;

            final var batteryAmountToReduce = traveledDistance * battery.getDischargeRate();
            battery.decreaseBatteryCharge(batteryAmountToReduce);
            return;
        }

        for (int i = 0; i < hoursAdvancement; i++) {
            final var chargingRate = getChargingRate(timeInfo.partOfDay());
            battery.increaseBatteryCharge(chargingRate);
        }
    }

    private int getChargingRate(final PartOfDay partOfDay) {
        if (partOfDay == PartOfDay.DAY) {
            return battery.getDayChargingRate();
        } else if (partOfDay == PartOfDay.EVENING) {
            return battery.getEveningChargingRate();
        } else if (partOfDay == PartOfDay.NIGHT) {
            return battery.getNightChargingRate();
        } else {
            return battery.getMorningChargingRate();
        }
    }

    public void reduceDistanceToStore(final int distanceTraveled) {
        currentDistanceToStore -= distanceTraveled;
        if (currentDistanceToStore < 0){
            currentDistanceToStore = 0;
        }
    }

    public void reduceDistanceToCustomer(final int distanceTraveled) {
        currentDistanceToCustomer -= distanceTraveled;
        if (currentDistanceToCustomer < 0){
            currentDistanceToCustomer = 0;
        }
    }

    public boolean isAtCustomerLocation() {
        return currentDistanceToCustomer <= 0 && currentDistanceToStore > 0;
    }

    public boolean isAtStoreLocation() {
        return currentDistanceToStore <= 0 && currentDistanceToCustomer <= 0;
    }

    public boolean isLoaded(){
        return remainingCapacity < totalCapacity;
    }
}

