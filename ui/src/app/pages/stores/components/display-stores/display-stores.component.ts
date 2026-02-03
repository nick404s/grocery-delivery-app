import { Component } from '@angular/core';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';
import { StoreApiClientService } from 'src/services/store-api-client.service';

@Component({
  selector: 'app-display-stores',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class DisplayStoresComponent extends CommandFormComponent {
  override id: string = 'display-stores';
  override title: string = 'Display Stores';

  constructor(private storeClient: StoreApiClientService) {
    super([]);
  }

  override sendCommand(): void {
    this.storeClient.displayStores()
      .subscribe(result => this.commandResult = result);
  }
}
