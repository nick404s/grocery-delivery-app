import { Component } from '@angular/core';
import { CommandFormComponent } from '../../../../components/command-form/command-form.component';
import { SystemApiClientService } from 'src/services/system-api-client.service';

@Component({
  selector: 'app-reset-repositories',
  templateUrl: '../../../../components/command-form/command-form.component.html',
  styleUrls: ['../../../../components/command-form/command-form.component.css']
})
export class ResetRepositoriesComponent extends CommandFormComponent {
  override id: string = 'reset-repositories';
  override title: string = 'Reset Repositories';

  constructor(private systemClient: SystemApiClientService) {
    super([]);
  }

  override sendCommand(): void {
    this.systemClient.resetRepositories()
      .subscribe(result => this.commandResult = result);
  }
}