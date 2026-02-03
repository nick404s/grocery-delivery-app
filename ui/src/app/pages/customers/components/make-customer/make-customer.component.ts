import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { CommandFormComponent } from 'src/app/components/command-form/command-form.component';
import { FormField } from 'src/app/models/form-field.model';
import { CustomerApiClientService } from 'src/services/customer-api-client.service';

@Component({
  selector: 'app-make-customer',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class MakeCustomerComponent extends CommandFormComponent {
  override id: string = 'make-customer';
  override title: string = 'Make Customer';

  constructor(private customerClient: CustomerApiClientService) {
    const fields: FormField[] = [
      new FormField('account', 'account', 'text', 'Account', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('firstName', 'firstName', 'text', 'First Name', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('lastName', 'lastName', 'text', 'Last Name', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('phone', 'phone', 'text', 'Phone', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('rating', 'rating', 'number', 'Rating', new FormControl(0, Validators.min(0))),
      new FormField('credit', 'credit', 'number', 'Credit', new FormControl(0, Validators.min(0)))
    ]
    super(fields);
  }

  override sendCommand(): void {
    const account = this.getControlValue('account');
    const firstName = this.getControlValue('firstName');
    const lastName = this.getControlValue('lastName');
    const phone = this.getControlValue('phone');
    const rating = this.getControlValue('rating');
    const credit = this.getControlValue('credit');
    this.customerClient.makeCustomer(account, firstName, lastName, phone, rating, credit)
      .subscribe(result => this.commandResult = result);
  }
}