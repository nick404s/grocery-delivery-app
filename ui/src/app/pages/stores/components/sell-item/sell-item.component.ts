import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';
import { StoreApiClientService } from 'src/services/store-api-client.service';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';

@Component({
  selector: 'app-sell-item',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class SellItemComponent extends CommandFormComponent {
  override id: string = 'sell-item';
  override title: string = 'Sell Item';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('storeName', 'storeName', 'text', 'Store Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('itemName', 'itemName', 'text', 'Item Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('weight', 'weight', 'number', 'Weight',
        new FormControl(0, Validators.min(0))), 
    ]
    super(fields);
  }

  override sendCommand(): void {
    const storeName = this.getControlValue('storeName');
    const itemName = this.getControlValue('itemName');
    const weight = this.getControlValue('weight');
    this.storeClient.sellItem(storeName, itemName, weight)
      .subscribe(result => this.commandResult = result);
  }
}