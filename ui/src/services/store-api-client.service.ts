import { Injectable } from "@angular/core";
import { ApiClientService } from "./api-client.service";
import { Observable } from "rxjs";
import { HttpClient } from "@angular/common/http";
import { DialogService } from "./dialog.service";

@Injectable({
    providedIn: 'root'
})
export class StoreApiClientService extends ApiClientService {
    constructor(httpClient: HttpClient, dialogService: DialogService){
        super("store", httpClient, dialogService);
    }

    public makeStore(name: string, revenue: number): Observable<any> {
        return this.post("make-store", { name, revenue });
    }

    public displayStores(): Observable<any> {
        return this.get("display-stores", null);
    }

    public makeDrone(storeName: string, droneId: number, loadingCapacity: number, 
        batteryDayChargingRate: number, batteryEveningChargingRate: number, 
        batteryNightChargingRate: number, batteryMorningChargingRate: number, 
        batteryDischargeRate: number, batteryCapacity: number): Observable<any> {
        return this.post("make-drone", {
            storeName, droneId, loadingCapacity, batteryDayChargingRate,
            batteryEveningChargingRate, batteryNightChargingRate, batteryMorningChargingRate,
            batteryDischargeRate, batteryCapacity
        });
    }

    public displayDrones(storeName: string): Observable<any> {
        return this.get("display-drones", { storeName });
    }

    public flyDrone(storeName: string, droneId: number, pilotAccount: string): Observable<any> {
        return this.post("fly-drone", { storeName, droneId, pilotAccount });
    }

    public sellItem(storeName: string, itemName: string, weight: number): Observable<any> {
        return this.post("sell-item", { storeName, itemName, weight });
    }

    public displayItems(storeName: string): Observable<any> {
        return this.get("display-items", { storeName });
    }
    
    public startOrder(storeName: string, orderId: string, droneId: number, customerId: string): Observable<any> {
        return this.post("start-order", { storeName, orderId, droneId, customerId });
    }
    
    public displayOrders(storeName: string): Observable<any> {
        return this.get("display-orders", { storeName });
    }

    public requestItem(storeName: string, orderId: string, itemName: string, quantity: number, price: number): Observable<any> {
        return this.post("request-item", { storeName, orderId, itemName, quantity, price });
    }

    public purchaseOrder(storeName: string, orderId: string): Observable<any> {
        return this.post("purchase-order", { storeName, orderId });
    }

    public cancelOrder(storeName: string, orderId: string): Observable<any> {
        return this.post("cancel-order", { storeName, orderId });
    }
    
    public transferOrder(storeName: string, orderId: string, newDroneId: number): Observable<any> {
        return this.post("transfer-order", { storeName, orderId, newDroneId });
    }
    
    public returnItem(storeName: string, customerId: string, orderId: string, itemName: string): Observable<any> {
        return this.post("return-item", { storeName, customerId, orderId, itemName });
    }
}