import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';
import { StoreApiClientService } from 'src/services/store-api-client.service';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';

@Component({
  selector: 'app-start-order',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class StartOrderComponent extends CommandFormComponent {
  override id: string = 'start-order';
  override title: string = 'Start Order';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('storeName', 'storeName', 'text', 'Store Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('orderId', 'orderId', 'text', 'Order Id',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('droneId', 'droneId', 'number', 'Drone Id',
        new FormControl(0, Validators.min(0))),
      new FormField('customerId', 'customerId', 'text', 'Customer Id',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)]))
    ]
    super(fields);
  }

  override sendCommand(): void {
    const storeName = this.getControlValue('storeName');
    const orderId = this.getControlValue('orderId');
    const droneId = this.getControlValue('droneId');
    const customerId = this.getControlValue('customerId');
    this.storeClient.startOrder(storeName, orderId, droneId, customerId)
      .subscribe(result => this.commandResult = result);
  }
}