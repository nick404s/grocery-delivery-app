package cs6310.group40.groceryexpress.api;

import cs6310.group40.groceryexpress.application.stores.*;
import cs6310.group40.groceryexpress.crosscutting.Utilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/store", produces = "text/plain")
public final class StoreController {
    private final StoreService storeService;

    @Autowired
    public StoreController(final StoreService storeService) {
        this.storeService = storeService;
    }

    @RequestMapping(value = "/make-store", method = RequestMethod.POST)
    public ResponseEntity<String> makeStore(@RequestParam final String name, @RequestParam final int revenue) {
        final var result = storeService.makeStore(name, revenue);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/display-stores", method = RequestMethod.GET)
    public ResponseEntity<String>displayStores() {
        final var result = storeService.displayStores();
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/make-drone", method = RequestMethod.POST)
    public ResponseEntity<String>makeDrone(
            @RequestParam final String storeName,
            @RequestParam final int droneId,
            @RequestParam final int loadingCapacity,
            @RequestParam(defaultValue = "2", value = "batteryDayChargingRate", required = false) final int batteryDayChargingRate,
            @RequestParam(defaultValue = "1", value = "batteryEveningChargingRate", required = false) final int batteryEveningChargingRate,
            @RequestParam(defaultValue = "0", value = "batteryNightChargingRate", required = false) final int batteryNightChargingRate,
            @RequestParam(defaultValue = "1", value = "batteryMorningChargingRate", required = false) final int batteryMorningChargingRate,
            @RequestParam(defaultValue = "1", value = "batteryDischargeRate", required = false) final int batteryDischargeRate,
            @RequestParam(defaultValue = "10", value = "batteryCapacity", required = false) final int batteryCapacity
    ) {
        final var result = storeService.makeDrone(
                storeName,
                droneId,
                loadingCapacity,
                batteryDayChargingRate,
                batteryEveningChargingRate,
                batteryNightChargingRate,
                batteryMorningChargingRate,
                batteryDischargeRate,
                batteryCapacity);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/display-drones", method = RequestMethod.GET)
    public ResponseEntity<String>displayDrones(@RequestParam final String storeName) {
        final var result = storeService.displayDrones(storeName);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/fly-drone", method = RequestMethod.POST)
    public ResponseEntity<String>flyDrone(@RequestParam final String storeName,
                           @RequestParam final int droneId,
                           @RequestParam final String pilotAccount) {
        final var result = storeService.flyDrone(storeName, droneId, pilotAccount);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/sell-item", method = RequestMethod.POST)
    public ResponseEntity<String>sellItem(@RequestParam final String storeName,
                           @RequestParam final String itemName,
                           @RequestParam final int weight) {
        final var result = storeService.sellItem(storeName, itemName, weight);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/display-items", method = RequestMethod.GET)
    public ResponseEntity<String>displayItems(@RequestParam final String storeName) {
        final var result = storeService.displayItems(storeName);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/start-order", method = RequestMethod.POST)
    public ResponseEntity<String>startOrder(
            @RequestParam final String storeName,
            @RequestParam final String orderId,
            @RequestParam final int droneId,
            @RequestParam final String customerId) {
        final var result = storeService.startOrder(storeName, orderId, droneId, customerId);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/display-orders", method = RequestMethod.GET)
    public ResponseEntity<String>displayOrders(@RequestParam final String storeName) {
        final var result = storeService.displayOrders(storeName);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/request-item", method = RequestMethod.POST)
    public ResponseEntity<String>requestItem(
            @RequestParam final String storeName,
            @RequestParam final String orderId,
            @RequestParam final String itemName,
            @RequestParam final int quantity,
            @RequestParam final int price) {
        final var result = storeService.requestItem(storeName, orderId, itemName, quantity, price);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/purchase-order", method = RequestMethod.POST)
    public ResponseEntity<String>purchaseOrder(@RequestParam final String storeName, @RequestParam final String orderId) {
        final var result = storeService.purchaseOrder(storeName, orderId);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/cancel-order", method = RequestMethod.POST)
    public ResponseEntity<String>cancelOrder(@RequestParam final String storeName, @RequestParam final String orderId) {
        final var result = storeService.cancelOrder(storeName, orderId);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/transfer-order", method = RequestMethod.POST)
    public ResponseEntity<String>transferOrder(@RequestParam final String storeName,
                                @RequestParam final String orderId,
                                @RequestParam final int newDroneId) {
        final var result = storeService.transferOrder(storeName, orderId, newDroneId);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/return-item", method = RequestMethod.POST)
    public ResponseEntity<String>returnItem(@RequestParam final String storeName,
                             @RequestParam final String customerId,
                             @RequestParam final String orderId,
                             @RequestParam final String itemName) {
        final var result = storeService.returnItem(storeName, customerId, orderId, itemName);
        return Utilities.commandResultToResponse(result);
    }
}
