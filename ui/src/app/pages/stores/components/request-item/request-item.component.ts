import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';
import { StoreApiClientService } from 'src/services/store-api-client.service';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';

@Component({
  selector: 'app-request-item',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class RequestItemComponent extends CommandFormComponent {
  override id: string = 'request-item';
  override title: string = 'Request Item';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('storeName', 'storeName', 'text', 'Store Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('orderId', 'orderId', 'text', 'Order Id',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('itemName', 'itemName', 'text', 'Item Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('quantity', 'quantity', 'number', 'Quantity',
        new FormControl(0, Validators.min(0))),
      new FormField('price', 'price', 'number', 'Price',
        new FormControl(0, Validators.min(0))), 
    ]
    super(fields);
  }

  override sendCommand(): void {
    const storeName = this.getControlValue('storeName');
    const orderId = this.getControlValue('orderId');
    const itemName = this.getControlValue('itemName');
    const quantity = this.getControlValue('quantity');
    const price = this.getControlValue('price');
    this.storeClient.requestItem(storeName, orderId, itemName, quantity, price)
      .subscribe(result => this.commandResult = result);
  }
}