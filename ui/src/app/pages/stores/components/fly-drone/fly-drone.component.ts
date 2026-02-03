import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';
import { StoreApiClientService } from 'src/services/store-api-client.service';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';

@Component({
  selector: 'app-fly-drone',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class FlyDroneComponent extends CommandFormComponent {
  override id: string = 'fly-drone';
  override title: string = 'Fly Drone';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('storeName', 'storeName', 'text', 'Store Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('droneId', 'droneId', 'number', 'Drone Id',
        new FormControl(0, Validators.min(0))),
      new FormField('pilotAccount', 'pilotAccount', 'text', 'Pilot Account',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
    ]
    super(fields);
  }

  override sendCommand(): void {
    const storeName = this.getControlValue('storeName');
    const droneId = this.getControlValue('droneId');
    const pilotAccount = this.getControlValue('pilotAccount');
    this.storeClient.flyDrone(storeName, droneId, pilotAccount)
      .subscribe(result => this.commandResult = result);
  }
}

