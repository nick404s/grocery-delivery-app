import { Component } from '@angular/core';
import { CommandFormComponent } from 'src/app/components/command-form/command-form.component';
import { CustomerApiClientService } from 'src/services/customer-api-client.service';

@Component({
  selector: 'app-display-customers',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class DisplayCustomersComponent extends CommandFormComponent {
  override id: string = 'display-customers';
  override title: string = 'Display Customers';

  constructor(private customerClient: CustomerApiClientService) {
    super([]);
  }

  override sendCommand(): void {
    this.customerClient.displayCustomers()
      .subscribe(result => this.commandResult = result);
  }
}
