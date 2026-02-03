package cs6310.group40.groceryexpress.domain;

import cs6310.group40.groceryexpress.crosscutting.Utilities;

import java.util.SortedMap;
import java.util.TreeMap;

public class Order {
    private final String orderID;
    private int droneID;
    private final String customerID;
    private final SortedMap<String, ItemLine> itemLines;

    private int timeOfPurchase;

    private int elapsedTimeSincePurchase;

    private final int EXPIRATION_TERM;
    private final int distanceBetweenStoreAndCustomer;

    private int currentTraveledDistance;

    private final int deliveryCost;


    public Order(String orderID, int droneID, String customerID, int distance) {
        this.orderID = orderID;
        this.droneID = droneID;
        this.customerID = customerID;
        this.itemLines = new TreeMap<>();
        this.distanceBetweenStoreAndCustomer = distance;
        currentTraveledDistance = distanceBetweenStoreAndCustomer;
        deliveryCost = distanceBetweenStoreAndCustomer;
        timeOfPurchase = 0;
        EXPIRATION_TERM = 24;
        elapsedTimeSincePurchase =0;
    }

    // for returning orders
    public Order(String orderID, String customerID, int distance) {
        this.orderID = orderID;
        this.customerID = customerID;
        this.itemLines = new TreeMap<>();
        this.distanceBetweenStoreAndCustomer = distance;
        deliveryCost = distanceBetweenStoreAndCustomer;
        timeOfPurchase = 0;
        EXPIRATION_TERM = 24;
        elapsedTimeSincePurchase =0;
        droneID = -1;
    }

    public boolean hasAssignedDrone(){
        return droneID >= 0;
    }

    public int getDeliveryCost() {
        return deliveryCost;
    }

    public void updateTraveledDistance(int distance){
        currentTraveledDistance -= distance;
    }

    public boolean isDelivered(){
        return currentTraveledDistance <= 0;
    }

    public int getDistance() {
        return distanceBetweenStoreAndCustomer;
    }

    public void updateExpirationTime(int addedTime){
        elapsedTimeSincePurchase += addedTime;
    }

    public boolean isExpiredForReturn(){
        return timeOfPurchase + elapsedTimeSincePurchase >= EXPIRATION_TERM;
    }

    public String getOrderID() {
        return orderID;
    }

    public void setTimeOfPurchase(int timeOfPurchase) {
        this.timeOfPurchase = timeOfPurchase;
    }

    public int getTimeOfPurchase() {
        return timeOfPurchase;
    }

    public int getItemLineCost(String itemName) {
        return itemLines.get(itemName).getCost();
    }

    public void deleteItemLine(String itemName) {
        itemLines.remove(itemName);
    }

    public int getItemQuantity(String itemName){
        return itemLines.get(itemName).getQuantity();
    }

    public int getItemUnitPrice(String itemName){
        return itemLines.get(itemName).getUnitPrice();
    }

    public int getItemLineWeight(String itemName) {
        return itemLines.get(itemName).getWeight();
    }

    public boolean hasNoItemLines(){
        return itemLines.isEmpty();
    }

    public void addItemLine(String itemName, Item item, int quantity, int unitPrice){
        itemLines.put(itemName, new ItemLine(item, quantity, unitPrice));
    }

    public boolean isItemPresent(String itemName){
        return itemLines.containsKey(itemName);
    }

    public int getOrderCost(){
        return itemLines.keySet().stream().mapToInt(key -> itemLines.get(key).getCost()).sum() + deliveryCost;
    }

    public int getOrderWeight(){
        return itemLines.keySet().stream().mapToInt(key -> itemLines.get(key).getWeight()).sum();
    }

    public int getDroneID() {
        return droneID;
    }

    public void setDroneID(int droneID) {
        this.droneID = droneID;
    }

    public String getCustomerID() {
        return customerID;
    }

    @Override
    public String toString() {
        final var result = String.format("orderID:%s,distance_to_customer:%d",
                                        orderID, distanceBetweenStoreAndCustomer);
        if (itemLines.size() == 0) {
            return result;
        }

        final var linesMessage = Utilities.composeStringFromMap(itemLines, ItemLine::toString);
        return result + ",added_delivery_cost:" + deliveryCost + "\n" + linesMessage;
    }
}
