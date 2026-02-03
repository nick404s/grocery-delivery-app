import { Component } from '@angular/core';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';
import { FormControl, Validators } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';
import { StoreApiClientService } from 'src/services/store-api-client.service';

@Component({
  selector: 'app-purchase-order',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class PurchaseOrderComponent extends CommandFormComponent {
  override id: string = 'purchase-order';
  override title: string = 'Purchase Order';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('storeName', 'storeName', 'text', 'Store Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('orderId', 'orderId', 'text', 'Order Id',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)]))
    ]
    super(fields);
  }

  override sendCommand(): void {
    const storeName = this.getControlValue('storeName');
    const orderId = this.getControlValue('orderId');
    this.storeClient.purchaseOrder(storeName, orderId)
      .subscribe(result => this.commandResult = result);
  }
}