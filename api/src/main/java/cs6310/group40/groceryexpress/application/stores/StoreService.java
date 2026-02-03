package cs6310.group40.groceryexpress.application.stores;

import cs6310.group40.groceryexpress.application.common.CommandResult;
import cs6310.group40.groceryexpress.application.customers.CustomerRepository;
import cs6310.group40.groceryexpress.application.environment.CoordinateService;
import cs6310.group40.groceryexpress.application.pilots.PilotRepository;
import cs6310.group40.groceryexpress.crosscutting.Utilities;
import cs6310.group40.groceryexpress.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StoreService {
    private final StoreRepository storeRepository;
    private final CustomerRepository customerRepository;
    private final PilotRepository pilotRepository;
    private final CoordinateService coordinateService;

    @Autowired
    public StoreService(final StoreRepository storeRepository,
                        final CustomerRepository customerRepository,
                        final PilotRepository pilotRepository,
                        final CoordinateService coordinateService) {
        this.storeRepository = storeRepository;
        this.customerRepository = customerRepository;
        this.pilotRepository = pilotRepository;
        this.coordinateService = coordinateService;
    }

    public CommandResult cancelOrder(final String storeName, final String orderId) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        if (!store.isOrderPresent(orderId)) {
            return CommandResult.Error("order_identifier_does_not_exist");
        }

        final var customerAccount = store.getOrderCustomerID(orderId);
        final var orderCost = store.getOrderCostByID(orderId);
        final var customer = customerRepository.findByAccount(customerAccount);

        customer.cancelOrderPayment(orderCost);
        store.cancelOrder(orderId);

        return CommandResult.OkChange();
    }

    public CommandResult transferOrder(final String storeName, final String orderId, final int newDroneId) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        if (!store.isOrderPresent(orderId)) {
            return CommandResult.Error("order_identifier_does_not_exist");
        }

        if (!store.isDronePresent(newDroneId)) {
            return CommandResult.Error("drone_identifier_does_not_exist");
        }

        if (!store.isDroneAbleToLiftOrder(orderId, newDroneId)) {
            return CommandResult.Error("new_drone_does_not_have_enough_capacity");
        }

        final var distanceToTravel = store.getOrderDistanceToTravel(orderId);
        if (!store.isDroneAbleToFlyDistance(newDroneId, distanceToTravel)) {
            return CommandResult.Error("drone_cannot_fly_the_distance");
        }

        if (store.isCurrentDrone(orderId, newDroneId)) {
            return CommandResult.OkChange("new_drone_is_current_drone_no_change");
        }


        store.transferOrderToNewDrone(orderId, newDroneId);
        return CommandResult.OkChange();
    }

    public CommandResult returnItem(final String storeName, final String customerId, final String orderId, final String itemName) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        if (!store.customerHasOrderHistory(customerId)) {
            return CommandResult.Error("customer_id_does_not_exist");
        }

        if (!store.customerHasOrdered(customerId, orderId)) {
            return CommandResult.Error("order_identifier_does_not_exist");
        }

        if (!store.isItemPresentInReturnedOrder(customerId, orderId, itemName)) {
            return CommandResult.Error("item_does_not_exist");
        }

        store.manageItemOrderReturn(customerId, orderId, itemName);
        final int moneyForReturnedItem = store.getMoneyToReturn();
        final var customer = customerRepository.findByAccount(customerId);
        customer.receiveMoneyForReturn(moneyForReturnedItem);

        return CommandResult.OkChange();
    }

    public CommandResult purchaseOrder(final String storeName, final String orderId) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        if (!store.isOrderPresent(orderId)) {
            return CommandResult.Error("order_identifier_does_not_exist");
        }

        if (!store.droneHasPilot(orderId)) {
            return CommandResult.Error("drone_needs_pilot");
        }

        if (!store.isDroneCharged(orderId)) {
            return CommandResult.Error("drone_needs_power");
        }

        if (!store.isDroneCurrentlyAvailable(orderId)) {
            return CommandResult.Error("drone_currently_is_not_available");
        }

        final var orderCost = store.getOrderCostByID(orderId);
        final var customerAccount = store.getOrderCustomerID(orderId);
        final var customer = customerRepository.findByAccount(customerAccount);
        customer.updateOnPurchase(orderCost);

        final var droneID = store.getOrderDroneID(orderId);
        final var pilot = pilotRepository.getByDroneId(droneID);

        // TODO: should a pilot get a success delivery after the actual delivery?
        pilot.addSuccessDelivery();
        store.updateOnPurchase(orderId);

        return CommandResult.OkChange();
    }

    public CommandResult requestItem(final String storeName, final String orderId,
                                     final String itemName, final int quantity, final int price) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        if (!store.isOrderPresent(orderId)) {
            return CommandResult.Error("order_identifier_does_not_exist");
        }

        if (!store.isItemPresentInStore(itemName)) {
            return CommandResult.Error("item_identifier_does_not_exist");
        }

        if (store.isItemPresentInOrder(orderId, itemName)) {
            return CommandResult.Error("item_already_ordered");
        }

        final var customerAccount = store.getOrderCustomerID(orderId);
        final var customer = customerRepository.findByAccount(customerAccount);
        final int itemLineCost = quantity * price;

        if (!customer.isAbleToPay(itemLineCost)) {
            return CommandResult.Error("customer_cant_afford_new_item");
        }

        if (!store.isDroneAbleToLiftItem(orderId, itemName, quantity)) {
            return CommandResult.Error("drone_cant_carry_new_item");
        }

        customer.addItemCost(itemLineCost);
        store.addItemLineToOrder(orderId, itemName, quantity, price);
        store.loadDrone(orderId, itemName);

        return CommandResult.OkChange();
    }

    public CommandResult displayOrders(final String storeName) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        final var orders = store.getStartedOrders();
        final var ordersDisplayResult = Utilities.composeStringFromList(orders, Order::toString);

        return CommandResult.OkDisplay(ordersDisplayResult);
    }

    public CommandResult startOrder(final String storeName, final String orderId, final int droneId, final String customerId) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        if (store.isOrderPresent(orderId)) {
            return CommandResult.Error("order_identifier_already_exists");
        }

        if (!store.isDronePresent(droneId)) {
            return CommandResult.Error("drone_identifier_does_not_exist");
        }

        if (!customerRepository.existsByAccount(customerId)) {
            return CommandResult.Error("customer_identifier_does_not_exist");
        }

        final var customer = customerRepository.findByAccount(customerId);
        var distanceToTravel = (int) Math.round(Math.sqrt((store.getCoordX() - customer.getCoordX())
                * (store.getCoordX() - customer.getCoordX())
                + (store.getCoordY() - customer.getCoordY())
                * (store.getCoordY() - customer.getCoordY())));

        distanceToTravel = distanceToTravel == 0
                ? 1
                : distanceToTravel;

        if (!store.isDroneAbleToFlyDistance(droneId, distanceToTravel)) {
            return CommandResult.Error("drone_cannot_fly_the_distance");
        }
        
        store.createOrder(orderId, droneId, customerId, distanceToTravel);
        return CommandResult.OkChange();
    }

    public CommandResult displayItems(final String storeName) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        final var items = store.getItems();
        final var itemsDisplayResult = Utilities.composeStringFromList(items, Item::toString);

        return CommandResult.OkDisplay(itemsDisplayResult);
    }

    public CommandResult sellItem(final String storeName, final String itemName, final int weight) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        if (store.isItemPresentInStore(itemName)) {
            return CommandResult.Error("item_identifier_already_exists");
        }

        store.sellItem(itemName, weight);
        return CommandResult.OkChange();
    }

    public CommandResult flyDrone(final String storeName, final int droneId, final String pilotAccount) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        if (!store.isDronePresent(droneId)) {
            return CommandResult.Error("drone_identifier_does_not_exist");
        }

        if (!pilotRepository.existsByAccount(pilotAccount)) {
            return CommandResult.Error("pilot_identifier_does_not_exist");
        }

        final var pilot = pilotRepository.getByAccount(pilotAccount);
        pilot.controlDrone(droneId);

        final var pilotName = pilot.getFullName();
        store.assignDrone(droneId, pilotName);

        return CommandResult.OkChange();
    }

    public CommandResult displayDrones(final String storeName) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        final var drones = store.getDrones();
        final var dronesDisplayResult = Utilities.composeStringFromList(drones, Drone::toString);

        return CommandResult.OkDisplay(dronesDisplayResult);
    }

    public CommandResult makeDrone(final String storeName, final int droneId,
                                     final int loadingCapacity, final int batteryDayChargingRate,
                                     final int batteryEveningChargingRate, final int batteryNightChargingRate,
                                     final int batteryMorningChargingRate, final int batteryDischargeRate,
                                     final int batteryCapacity) {
        final var store = storeRepository.findByName(storeName);
        if (store == null) {
            return CommandResult.Error("store_identifier_does_not_exist");
        }

        if (store.isDronePresent(droneId)) {
            return CommandResult.Error("drone_identifier_already_exists");
        }

        final var battery = new Battery(
                batteryDayChargingRate,
                batteryEveningChargingRate,
                batteryNightChargingRate,
                batteryMorningChargingRate,
                batteryDischargeRate,
                batteryCapacity
        );
        store.addDrone(droneId, loadingCapacity, battery);
        return CommandResult.OkChange();
    }

    public CommandResult displayStores() {
        final var stores = storeRepository.getAll();
        final var storesDisplayResult = Utilities.composeStringFromList(stores, Store::toString);

        return CommandResult.OkDisplay(storesDisplayResult);
    }

    public CommandResult makeStore(final String name, final int revenue) {
        final var exists = storeRepository.existsByName(name);
        if (exists) {
            return CommandResult.Error("store_identifier_already_exists");
        }

        final var coords = coordinateService.getNextCoordinates();
        final var store = new Store(name, revenue, coords.getKey(), coords.getValue());
        storeRepository.add(name, store);

        return CommandResult.OkChange();
    }
}
