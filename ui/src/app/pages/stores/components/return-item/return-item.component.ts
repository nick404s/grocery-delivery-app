import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';
import { StoreApiClientService } from 'src/services/store-api-client.service';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';

@Component({
  selector: 'app-return-item',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class ReturnItemComponent extends CommandFormComponent {
  override id: string = 'return-item';
  override title: string = 'Return Item';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('storeName', 'storeName', 'text', 'Store Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('customerId', 'customerId', 'text', 'Customer Id',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('orderId', 'orderId', 'text', 'Order Id',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('itemName', 'itemName', 'text', 'Item Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)]))
    ]
    super(fields);
  }

  override sendCommand(): void {
    const storeName = this.getControlValue('storeName');
    const customerId = this.getControlValue('customerId');
    const orderId = this.getControlValue('orderId');
    const itemName = this.getControlValue('itemName');
    this.storeClient.returnItem(storeName, customerId, orderId, itemName)
      .subscribe(result => this.commandResult = result);
  }
}
