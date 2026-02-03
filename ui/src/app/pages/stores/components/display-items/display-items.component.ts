import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';
import { StoreApiClientService } from 'src/services/store-api-client.service';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';

@Component({
  selector: 'app-display-items',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class DisplayItemsComponent extends CommandFormComponent {
  override id: string = 'display-items';
  override title: string = 'Display Items';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('storeName', 'storeName', 'text', 'Store Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
    ]
    super(fields);
  }

  override sendCommand(): void {
    const storeName = this.getControlValue('storeName');
    this.storeClient.displayItems(storeName)
      .subscribe(result => this.commandResult = result);
  }
}
