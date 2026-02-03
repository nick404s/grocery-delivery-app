import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';
import { StoreApiClientService } from 'src/services/store-api-client.service';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';

@Component({
  selector: 'app-make-drone',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class MakeDroneComponent extends CommandFormComponent {
  override id: string = 'make-drone';
  override title: string = 'Make Drone';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('storeName', 'storeName', 'text', 'Store Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('droneId', 'droneId', 'number', 'Drone Id',
        new FormControl(0, Validators.min(0))),
      new FormField('loadingCapacity', 'loadingCapacity', 'number', 'Loading Capacity',
        new FormControl(0, Validators.min(0))),
      new FormField('batteryDayChargingRate', 'batteryDayChargingRate', 'number', 'Battery Day Charging Rate',
        new FormControl(0, Validators.min(0))),
      new FormField('batteryEveningChargingRate', 'batteryEveningChargingRate', 'number', 'Battery Evening Charging Rate',
        new FormControl(0, Validators.min(0))),
      new FormField('batteryNightChargingRate', 'batteryNightChargingRate', 'number', 'Battery Night Charging Rate',
        new FormControl(0, Validators.min(0))),
      new FormField('batteryMorningChargingRate', 'batteryMorningChargingRate', 'number', 'Battery Morning Charging Rate',
        new FormControl(0, Validators.min(0))),
      new FormField('batteryDischargeRate', 'batteryDischargeRate', 'number', 'Battery Discharge Rate',
        new FormControl(0, Validators.min(0))),
      new FormField('batteryCapacity', 'batteryCapacity', 'number', 'Battery Capacity',
        new FormControl(0, Validators.min(0))),
    ]
    super(fields);
  }

  override sendCommand(): void {
    const storeName = this.getControlValue('storeName');
    const droneId = this.getControlValue('droneId');
    const loadingCapacity = this.getControlValue('loadingCapacity');
    const batteryDayChargingRate = this.getControlValue('batteryDayChargingRate');
    const batteryEveningChargingRate = this.getControlValue('batteryEveningChargingRate');
    const batteryNightChargingRate = this.getControlValue('batteryNightChargingRate');
    const batteryMorningChargingRate = this.getControlValue('batteryMorningChargingRate');
    const batteryDischargeRate = this.getControlValue('batteryDischargeRate');
    const batteryCapacity = this.getControlValue('batteryCapacity');
    this.storeClient.makeDrone(storeName, droneId, loadingCapacity,
      batteryDayChargingRate, batteryEveningChargingRate, batteryNightChargingRate, batteryMorningChargingRate,
      batteryDischargeRate, batteryCapacity)
      .subscribe(result => this.commandResult = result);
  }
}