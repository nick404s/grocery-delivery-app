import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';
import { StoreApiClientService } from 'src/services/store-api-client.service';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';

@Component({
  selector: 'app-transfer-order',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class TransferOrderComponent extends CommandFormComponent {
  override id: string = 'transfer-order';
  override title: string = 'Transfer Order';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('storeName', 'storeName', 'text', 'Store Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('orderId', 'orderId', 'text', 'Order Id',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('newDroneId', 'newDroneId', 'number', 'New Drone Id',
        new FormControl(0, Validators.min(0)))
    ]
    super(fields);
  }

  override sendCommand(): void {
    const storeName = this.getControlValue('storeName');
    const orderId = this.getControlValue('orderId');
    const newDroneId = this.getControlValue('newDroneId');
    this.storeClient.transferOrder(storeName, orderId, newDroneId)
      .subscribe(result => this.commandResult = result);
  }
}