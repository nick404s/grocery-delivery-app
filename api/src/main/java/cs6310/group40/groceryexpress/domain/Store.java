package cs6310.group40.groceryexpress.domain;

import cs6310.group40.groceryexpress.application.environment.TimeInfo;


import java.util.*;

public class Store {
    private final String storeName;
    private final int coordX;
    private final int coordY;
    private final SortedMap<String, Item> items;
    private final SortedMap<Integer, Drone> drones;
    private final SortedMap<String, Order> startedOrders;
    private final Map<String, Map<String, Order>> eligibleForReturnOrders;
    private final Map<String, Order> shippedOrders;
    private final Map<String, Order> returnedOrders;
    private int revenue;
    private int numberOfPurchasedOrders;
    private int numberOfOverloads;
    private int numberOfSuccessfulTransfers;
    private int moneyToReturn;


    public Store(final String storeName, final int revenue, final int coordX, final int coordY) {
        this.storeName = storeName;
        this.revenue = revenue;
        this.coordX = coordX;
        this.coordY = coordY;
        items = new TreeMap<>();
        startedOrders = new TreeMap<>();
        drones = new TreeMap<>();
        eligibleForReturnOrders = new HashMap<>();
        shippedOrders = new HashMap<>();
        returnedOrders = new HashMap<>();
        moneyToReturn = 0;
        numberOfPurchasedOrders = 0;
        numberOfOverloads = 0;
        numberOfSuccessfulTransfers = 0;
    }

    public int getOrderDistanceToTravel(final String orderID) {
        return startedOrders.get(orderID).getDistance();
    }

    public void updateOnTimeChange(final TimeInfo timeInfo, final int hoursAdvancement) {

        // our drones speed is 1 unit of distance per hour
        // so the traveled distance is the hours advancement
        final int traveledDistanceForTimePeriod = hoursAdvancement;

        updateDrones(timeInfo, hoursAdvancement, traveledDistanceForTimePeriod);
        updateEligibleForReturnOrdersExpirationTime(hoursAdvancement);
        removeExpiredForReturnOrders();
        sendDronesToPickUpReturnedOrders();
    }

    public void updateDrones(final TimeInfo timeInfo, final int hoursAdvancement, final int traveledDistanceForTimePeriod) {

        drones.values().forEach(drone -> {

            drone.updateBatteryCharge(timeInfo, hoursAdvancement);

            // check the flying drones
            if (drone.isFlying()) {

                // check direction
                if (drone.isHeadingToCustomer()) {

                    // update distance
                    drone.reduceDistanceToCustomer(traveledDistanceForTimePeriod);

                    // check location and the load
                    if (drone.isAtCustomerLocation() && drone.isLoaded()) {
                        transferOrderToCustomer(drone);
                    } else {
                        pickUpOrderFromCustomer(drone);
                    }
                } else if (drone.isHeadingToStore()){ // check direction

                        // update distance
                        drone.reduceDistanceToStore(traveledDistanceForTimePeriod);

                        // check location
                        if (drone.isAtStoreLocation() && drone.isLoaded()) {
                            transferReturnedOrderToStore(drone);
                        } else {
                            drone.resetForNewFlight();
                        }
                }
            } else {
                // check the location and current charge
                if (drone.isHeadingToStore() && drone.isChargedToFlyToStore()) {

                    // send the drone back to store
                    drone.setFlying(true);
                }
            }
        });
    }

    private void transferReturnedOrderToStore(final Drone drone) {

        final int droneID = drone.getDroneID();

        final Order returnedOrder = findOrderByDroneID(droneID, returnedOrders);
        drone.deleteOrder();

        if (returnedOrder != null) {
            returnedOrders.remove(returnedOrder.getOrderID());
        }

        drone.resetForNewFlight();
    }


    private void pickUpOrderFromCustomer(final Drone drone) {

        final int droneID = drone.getDroneID();
        // find the drone's order to pick up
        final Order orderToPickup = findOrderByDroneID(droneID, returnedOrders);

        // check if there is an order
        if (orderToPickup != null) {

            // change the drone's direction
            drone.setHeadingToCustomer(false);
            drone.setHeadingToStore(true);

            drone.load(orderToPickup.getOrderWeight());

            // check the drone's charge
            if (!drone.isChargedToFlyToStore()) {
                drone.setFlying(false);
            }
        }
    }

    private void transferOrderToCustomer(final Drone drone) {

        final int droneID = drone.getDroneID();
        // find the drone's deliveredOrder
        final Order deliveredOrder = findOrderByDroneID(droneID, shippedOrders);

        drone.unload(deliveredOrder.getOrderWeight());
        drone.deleteOrder();

        // change direction to the store
        drone.setHeadingToCustomer(false);
        drone.setHeadingToStore(true);

        // calculate overloads
        updateOverloads(drone.getNumberOfOrders());

        // delete the delivered order from the collection
        shippedOrders.remove(deliveredOrder.getCustomerID());

        // check if drone is not charged enough to get back
        if (!drone.isCurrentlyChargedForDistance(deliveredOrder.getDistance())) {
            // charge the drone
            drone.setFlying(false);
        }
    }

    private Order findOrderByDroneID(final int droneID, final Map<String, Order> orders) {
        return orders
                .values()
                .stream()
                .filter(order -> order.getDroneID() == droneID)
                .findFirst()
                .orElse(null);
    }

    private void sendDronesToPickUpReturnedOrders() {

        if (returnedOrders.values().isEmpty()) {
            return;
        }
        returnedOrders.values().forEach(this::sendDroneToCustomer);
    }


    private void sendDroneToCustomer(final Order order) {

        final Drone drone = findAvailableDrone(order.getDistance(), order.getOrderWeight());

        if (drone != null) {
            order.setDroneID(drone.getDroneID());
            drone.addOrder();
            drone.setDistanceToTravel(order.getDistance());
            drone.setFlying(true);
            drone.setHeadingToCustomer(true);
        }
    }

    private void updateEligibleForReturnOrdersExpirationTime(final int hoursAdvancement) {
        eligibleForReturnOrders
                .values()
                .forEach(customerOrders -> customerOrders
                        .values().forEach(order -> {
                            // update the expiration time
                            order.updateExpirationTime(hoursAdvancement);
                        }));
    }

    private void removeExpiredForReturnOrders(){

        eligibleForReturnOrders
                .values()
                .forEach(customer -> customer
                        .values()
                        .removeIf(Order::isExpiredForReturn));

        removeCustomersHistoryOfReturnedOrders();
    }

    private void removeCustomersHistoryOfReturnedOrders(){
        eligibleForReturnOrders.entrySet().removeIf(customerRecord ->customerRecord.getValue().isEmpty());
    }

    public List<Order> getStartedOrders() {
        return startedOrders.values().stream().toList();
    }

    public List<Drone> getDrones() {
        return drones.values().stream().toList();
    }

    private <T> T find(final Object anID, final SortedMap<?, ?> elements) {
        @SuppressWarnings("unchecked") final T element = (T) elements.get(anID);
        return element;
    }

    public boolean customerHasOrderHistory(final String customerId) {
        return eligibleForReturnOrders.containsKey(customerId);
    }

    public boolean isItemPresentInReturnedOrder(final String customerId, final String orderId, final String itemName) {
        return eligibleForReturnOrders.get(customerId).get(orderId).isItemPresent(itemName);
    }

    public boolean customerHasOrdered(final String customerId, final String orderId) {
        return eligibleForReturnOrders.get(customerId).containsKey(orderId);
    }

    public boolean isDronePresent(final int droneID) {
        return drones.containsKey(droneID);
    }

    public boolean isOrderPresent(final String orderID) {
        return startedOrders.containsKey(orderID);
    }

    public boolean isItemPresentInStore(final String itemName) {
        return items.containsKey(itemName);
    }

    public boolean isItemPresentInOrder(final String orderID, final String itemName) {
        final Order order = find(orderID, startedOrders);
        return order.isItemPresent(itemName);
    }

    public void sellItem(final String itemName, final int itemWeight) {
        items.put(itemName, new Item(itemName, itemWeight));
    }

    public List<Item> getItems() {
        return items.values().stream().toList();
    }

    public void addDrone(final int droneID, final int weightCapacity, final Battery battery) {
        drones.put(droneID, new Drone(droneID, weightCapacity, battery));
    }

    public void assignDrone(final int droneID, final String pilotName) {
        final Drone drone = find(droneID, drones);
        drone.setFlownBy(pilotName);
    }

    public void createOrder(final String orderID, final int droneID, final String customerID, final int distance) {
        final Drone drone = find(droneID, drones);
        startedOrders.put(orderID, new Order(orderID, droneID, customerID, distance));
        drone.addOrder();
    }

    public void cancelOrder(final String orderID) {

        final Order order = find(orderID, startedOrders);

        final Drone drone = findOrderDrone(orderID);

        drone.unload(order.getOrderWeight());

        drone.deleteOrder();

        startedOrders.remove(orderID);
    }


    public void addItemLineToOrder(final String orderID, final String itemName, final int quantity, final int unitPrice) {

        final Order order = find(orderID, startedOrders);

        final Item item = find(itemName, items);

        order.addItemLine(itemName, item, quantity, unitPrice);
    }

    public void loadDrone(final String orderID, final String itemName) {

        final Order order = find(orderID, startedOrders);

        final int lineWeight = order.getItemLineWeight(itemName);

        final Drone drone = findOrderDrone(orderID);

        drone.load(lineWeight);
    }

    public String getOrderCustomerID(final String orderID) {

        final Order order = find(orderID, startedOrders);

        return order.getCustomerID();
    }

    public boolean isDroneAbleToLiftItem(final String orderID, final String itemName, final int quantity) {

        final Drone drone = findOrderDrone(orderID);

        final Item item = find(itemName, items);

        final int itemWeight = item.getItemWeight();

        final int itemLineWeight = itemWeight * quantity;

        return drone.isAbleToLift(itemLineWeight);
    }

    public boolean isDroneAbleToLiftOrder(final String orderID, final int droneID) {

        final Order order = find(orderID, startedOrders);

        final int orderWeight = order.getOrderWeight();

        final Drone drone = find(droneID, drones);

        return drone.isAbleToLift(orderWeight);
    }

    public boolean isDroneAbleToFlyDistance(final int droneID, final int distance) {
        final Drone drone = find(droneID, drones);
        return drone.isAbleToFlyDistance(distance);
    }

    public boolean isDroneCharged(final String orderID) {

        final Drone drone = findOrderDrone(orderID);

        final int distance = startedOrders.get(orderID).getDistance();

        return drone.isCurrentlyChargedForDistance(distance);
    }

    public boolean droneHasPilot(final String orderID) {
        final Drone drone = findOrderDrone(orderID);
        return drone.hasPilot();
    }

    private Drone findOrderDrone(final String orderID) {
        final Order order = find(orderID, startedOrders);
        return find(order.getDroneID(), drones);
    }


    public boolean isCurrentDrone(final String orderID, final int newDroneID) {

        final Order order = find(orderID, startedOrders);

        final int currentDroneID = order.getDroneID();

        return currentDroneID == newDroneID;
    }


    public void transferOrderToNewDrone(final String orderID, final int newDroneID) {

        final Order order = find(orderID, startedOrders);

        // find the current drone of the order
        final Drone currentDrone = findOrderDrone(orderID);

        currentDrone.deleteOrder();

        // find the new drone for the order
        final Drone newDrone = find(newDroneID, drones);

        newDrone.addOrder();

        order.setDroneID(newDroneID);

        numberOfSuccessfulTransfers++;
    }


    public void updateOnPurchase(final String orderID) {

        final Order order = find(orderID, startedOrders);
        final int distanceToTravel = order.getDistance();

        final int timeOfPurchase = 0;

        order.setTimeOfPurchase(timeOfPurchase);

        // send drone to customer
        final Drone drone = findOrderDrone(orderID);
        drone.setFlying(true);
        drone.setDistanceToTravel(distanceToTravel);
        drone.setHeadingToCustomer(true);

        // move the order to the shipped for delivery orders
        shippedOrders.put(orderID, order);

        numberOfPurchasedOrders++;
        revenue += order.getOrderCost();

        // move the order to the eligible for return orders
        addEligibleForReturnOrder(order.getCustomerID(), orderID, order);

        startedOrders.remove(orderID);
    }

    public void updateOverloads(final int numberOfOrders) {
        if (numberOfOrders > 0) {
            numberOfOverloads += numberOfOrders;
        }
    }


    private void addEligibleForReturnOrder(final String customerID, final String orderID, final Order order) {

        if (customerHasOrderHistory(customerID)) {

            final var customerOrders = eligibleForReturnOrders.get(customerID);

            // check if the customer already has two orders
            if (customerOrders.size() >= 2) {

                // find order with the earlier time of purchase
                final Optional<Order> orderToDelete = customerOrders.values()
                        .stream()
                        .max(Comparator.comparing(Order::getTimeOfPurchase));

                final String orderToDeleteID = orderToDelete.get().getOrderID();

                if (orderToDeleteID != null) {
                    // delete the older order
                    customerOrders.remove(orderToDeleteID);
                }
            }

            customerOrders.put(orderID, order);
        } else {
            // create the eligible for return order record
            final HashMap<String, Order> returnedOrder = new HashMap<>();
            returnedOrder.put(orderID, order);
            eligibleForReturnOrders.put(customerID, returnedOrder);
        }
    }

    public void manageItemOrderReturn(final String customerId, final String orderId, final String itemName) {
        final Order orderToReturn;

        // get order from the eligible for return orders
        final Order order = eligibleForReturnOrders.get(customerId).get(orderId);

        final int itemLineQuantity = order.getItemQuantity(itemName);
        final int itemUnitPrice = order.getItemUnitPrice(itemName);
        final Item item = items.get(itemName);

        // check if the order already exists in the orders for return
        if (returnedOrders.containsKey(orderId)) {

            orderToReturn = returnedOrders.get(orderId);
        } else {
            // get data from the order to create an Order to return
            final int distance = order.getDistance();

            // create an Order to return with not initialized DroneID
            orderToReturn = new Order(orderId, customerId, distance);

            // add to the collection for return
            returnedOrders.put(orderId, order);
        }
        // add the ItemLine to return
        orderToReturn.addItemLine(itemName, item, itemLineQuantity, itemUnitPrice);

        // collect the item cost
        int amountOfMoneyToReturn = order.getItemLineCost(itemName);

        // delete the item line from the order
        order.deleteItemLine(itemName);

        // if no items in the order left remove the order from the collection
        // and collect the delivery cost
        if (order.hasNoItemLines()) {
            amountOfMoneyToReturn += order.getDeliveryCost();
            eligibleForReturnOrders.get(customerId).remove(orderId); // IMMUTABLE?
            numberOfPurchasedOrders--;
        }

        // collect the money to return
        manageMoneyForReturn(amountOfMoneyToReturn);

        // if the customer doesn't have more eligible for return orders
        // delete the customer's history from the records
        if (eligibleForReturnOrders.get(customerId).isEmpty()) {
            eligibleForReturnOrders.remove(customerId);
        }
    }

    public void manageMoneyForReturn(final int amount) {
        moneyToReturn = amount;
        revenue -= moneyToReturn;
    }

    public int getMoneyToReturn() {
        return moneyToReturn;
    }

    private Drone findAvailableDrone(final int distance, final int weight) {
        return drones
                .values()
                .stream()
                .filter(drone -> drone.isAbleToFlyDistance(distance) && drone.hasNoOrders()
                        && drone.isAbleToLift(weight) && drone.hasPilot()
                        && drone.isAtStoreLocation() && !drone.isFlying())
                .findFirst()
                .orElse(null);
    }


    public int getOrderDroneID(final String orderID) {
        final Order order = find(orderID, startedOrders);
        return order.getDroneID();
    }

    public int getOrderCostByID(final String orderID) {
        final Order order = find(orderID, startedOrders);
        return order.getOrderCost();
    }

    public String getEfficiency() {
        return "name:" + storeName +
                ",purchases:" + numberOfPurchasedOrders +
                ",overloads:" + numberOfOverloads +
                ",transfers:" + numberOfSuccessfulTransfers;
    }

    public int getCoordX() {
        return coordX;
    }

    public int getCoordY() {
        return coordY;
    }

    @Override
    public String toString() {
        return "name:" + storeName +
                ",revenue:" + revenue;
    }

    public boolean isDroneCurrentlyAvailable(final String orderId) {
        final Drone drone = findOrderDrone(orderId);
        return drone.isAtStoreLocation() && !drone.isFlying();
    }
}
