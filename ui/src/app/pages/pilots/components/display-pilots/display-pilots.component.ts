import { Component } from '@angular/core';
import { CommandFormComponent } from 'src/app/components/command-form/command-form.component';
import { PilotApiClientService } from 'src/services/pilot-api-client.service';

@Component({
  selector: 'app-display-pilots',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class DisplayPilotsComponent extends CommandFormComponent {
  override id: string = 'display-pilots';
  override title: string = 'Display Pilots';

  constructor(private pilotClient: PilotApiClientService) {
    super([]);
  }

  override sendCommand(): void {
    this.pilotClient.displayPilots()
      .subscribe(result => this.commandResult = result);
  }
}
