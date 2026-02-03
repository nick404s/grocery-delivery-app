import { Component } from '@angular/core';
import { FormControl, Validators } from '@angular/forms';
import { CommandFormComponent } from 'src/app/components/command-form/command-form.component';
import { FormField } from 'src/app/models/form-field.model';
import { PilotApiClientService } from 'src/services/pilot-api-client.service';

@Component({
  selector: 'app-make-pilot',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class MakePilotComponent extends CommandFormComponent {
  override id: string = 'make-pilot';
  override title: string = 'Make Pilot';

  constructor(private pilotClient: PilotApiClientService) {
    const fields: FormField[] = [
      new FormField('account', 'account', 'text', 'Account', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('firstName', 'firstName', 'text', 'First Name', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('lastName', 'lastName', 'text', 'Last Name', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('phone', 'phone', 'text', 'Phone', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('taxId', 'taxId', 'text', 'Tax Id', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('licenseId', 'licenseId', 'text', 'License Id', new FormControl('', [Validators.required, Validators.minLength(2), Validators.maxLength(32)])),
      new FormField('experienceLevel', 'experienceLevel', 'number', 'Experience Level', new FormControl(0, Validators.min(0)))
    ]
    super(fields);
  }

  override sendCommand(): void {
    const account = this.getControlValue('account');
    const firstName = this.getControlValue('firstName');
    const lastName = this.getControlValue('lastName');
    const phone = this.getControlValue('phone');
    const taxId = this.getControlValue('taxId');
    const licenseId = this.getControlValue('licenseId');
    const experienceLevel = this.getControlValue('experienceLevel');
    this.pilotClient.makePilot(account, firstName, lastName, phone, taxId, licenseId, experienceLevel)
      .subscribe(result => this.commandResult = result);
  }
}