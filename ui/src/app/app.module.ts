import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { AppComponent } from './app.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { RouterModule, Routes } from '@angular/router';

import { NavigationComponent } from './components/navigation/navigation.component';
import { StoresComponent } from './pages/stores/stores.component';
import { CancelOrderComponent } from './pages/stores/components/cancel-order/cancel-order.component';
import { DisplayDronesComponent } from './pages/stores/components/display-drones/display-drones.component';
import { DisplayItemsComponent } from './pages/stores/components/display-items/display-items.component';
import { DisplayOrdersComponent } from './pages/stores/components/display-orders/display-orders.component';
import { DisplayStoresComponent } from './pages/stores/components/display-stores/display-stores.component';
import { FlyDroneComponent } from './pages/stores/components/fly-drone/fly-drone.component';
import { MakeDroneComponent } from './pages/stores/components/make-drone/make-drone.component';
import { MakeStoreComponent } from './pages/stores/components/make-store/make-store.component';
import { PurchaseOrderComponent } from './pages/stores/components/purchase-order/purchase-order.component';
import { RequestItemComponent } from './pages/stores/components/request-item/request-item.component';
import { ReturnItemComponent } from './pages/stores/components/return-item/return-item.component';
import { SellItemComponent } from './pages/stores/components/sell-item/sell-item.component';
import { StartOrderComponent } from './pages/stores/components/start-order/start-order.component';
import { TransferOrderComponent } from './pages/stores/components/transfer-order/transfer-order.component';
import { CustomersComponent } from './pages/customers/customers.component';
import { PilotsComponent } from './pages/pilots/pilots.component';
import { PageNotFoundComponent } from './pages/page-not-found/page-not-found.component';
import { MakeCustomerComponent } from './pages/customers/components/make-customer/make-customer.component';
import { DisplayCustomersComponent } from './pages/customers/components/display-customers/display-customers.component';
import { MakePilotComponent } from './pages/pilots/components/make-pilot/make-pilot.component';
import { DisplayPilotsComponent } from './pages/pilots/components/display-pilots/display-pilots.component';
import { DialogComponent } from './components/dialog/dialog.component';
import { SystemComponent } from './pages/system/system.component';
import { AdvanceHoursComponent } from './pages/system/components/advance-hours/advance-hours.component';
import { DisplayEfficiencyComponent } from './pages/system/components/display-efficiency/display-efficiency.component';
import { ResetRepositoriesComponent } from './pages/system/components/reset-repositories/reset-repositories.component';

const routes: Routes = [
  { path: 'customers', component: CustomersComponent },
  { path: 'pilots', component: PilotsComponent },
  { path: 'stores', component: StoresComponent },
  { path: 'system', component: SystemComponent },
  { path: '',   redirectTo: '/stores', pathMatch: 'full' },
  { path: '**', component: PageNotFoundComponent }
];

@NgModule({
  declarations: [
    AppComponent,
    MakeStoreComponent,
    DisplayStoresComponent,
    MakeDroneComponent,
    MakeDroneComponent,
    DisplayDronesComponent,
    FlyDroneComponent,
    SellItemComponent,
    DisplayItemsComponent,
    StartOrderComponent,
    DisplayOrdersComponent,
    RequestItemComponent,
    PurchaseOrderComponent,
    CancelOrderComponent,
    TransferOrderComponent,
    ReturnItemComponent,
    NavigationComponent,
    StoresComponent,
    CustomersComponent,
    PilotsComponent,
    PageNotFoundComponent,
    MakeCustomerComponent,
    DisplayCustomersComponent,
    MakePilotComponent,
    DisplayPilotsComponent,
    DialogComponent,
    SystemComponent,
    AdvanceHoursComponent,
    DisplayEfficiencyComponent,
    ResetRepositoriesComponent,
  ],
  imports: [
    BrowserModule,
    HttpClientModule,
    FormsModule,
    ReactiveFormsModule,
    RouterModule.forRoot(routes)
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
