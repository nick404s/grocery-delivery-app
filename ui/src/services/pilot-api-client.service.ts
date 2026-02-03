import { Injectable } from '@angular/core';
import { ApiClientService } from './api-client.service';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { DialogService } from './dialog.service';

@Injectable({
  providedIn: 'root'
})
export class PilotApiClientService extends ApiClientService {
  constructor(httpClient: HttpClient, dialogService: DialogService) {
    super("pilot", httpClient, dialogService);
  }

  public makePilot(account: string, firstName: string, lastName: string, phone: string,
                   taxId: string, licenseId: string, experienceLevel: number): Observable<any> {
    return this.post("make-pilot", { account, firstName, lastName, phone, taxId, licenseId, experienceLevel });
  }

  public displayPilots(): Observable<any> {
    return this.get("display-pilots", null);
  }
}
