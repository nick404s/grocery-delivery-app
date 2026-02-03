import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { StoreApiClientService } from 'src/services/store-api-client.service';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';
import { FormField } from 'src/app/models/form-field.model';

@Component({
  selector: 'app-make-store',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class MakeStoreComponent extends CommandFormComponent {
  override id: string = 'make-store';
  override title: string = 'Make Store';

  constructor(private storeClient: StoreApiClientService) {
    const fields: FormField[] = [
      new FormField('name', 'name', 'text', 'Name',
        new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('revenue', 'revenue', 'number', 'Revenue',
        new FormControl(0, Validators.min(0)))
    ]
    super(fields);
  }

  override sendCommand(): void {
    const name = this.getControlValue('name');
    const revenue = this.getControlValue('revenue');
    this.storeClient.makeStore(name, revenue)
      .subscribe(result => this.commandResult = result);
  }
}
