import { Component } from '@angular/core';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';
import { SystemApiClientService } from 'src/services/system-api-client.service';

@Component({
  selector: 'app-display-efficiency',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class DisplayEfficiencyComponent extends CommandFormComponent {
  override id: string = 'display-efficiency';
  override title: string = 'Display Efficiency';

  constructor(private systemClient: SystemApiClientService) {
    super([]);
  }

  override sendCommand(): void {
    this.systemClient.displayEfficiency()
      .subscribe(result => this.commandResult = result);
  }
}