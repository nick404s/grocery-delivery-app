import { Component } from '@angular/core';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';
import { FormField } from 'src/app/models/form-field.model';
import { FormControl, Validators } from '@angular/forms';
import { SystemApiClientService } from 'src/services/system-api-client.service';

@Component({
  selector: 'app-advance-hours',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class AdvanceHoursComponent extends CommandFormComponent {
  override id: string = 'advance-hours';
  override title: string = 'Advance Hours';

  constructor(private systemClient: SystemApiClientService) {
    const fields: FormField[] = [
      new FormField('amount', 'amount', 'number', 'Amount',
        new FormControl(0, [Validators.min(1), Validators.max(24)])),
    ]
    super(fields);
  }

  override sendCommand(): void {
    const amount = this.getControlValue('amount');
    this.systemClient.advanceHours(amount)
      .subscribe(result => this.commandResult = result);
  }
}