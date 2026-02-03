import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ApiClientService } from './api-client.service';
import { DialogService } from './dialog.service';

@Injectable({
  providedIn: 'root'
})
export class SystemApiClientService extends ApiClientService {

  constructor(httpClient: HttpClient, dialogService: DialogService) {
    super("system", httpClient, dialogService);
  }

  public advanceHours(amount: number): Observable<any> {
    return this.post("advance-hours", { amount });
  }
  
  public displayEfficiency(): Observable<any> {
    return this.get("display-efficiency", null);
  }

  public resetRepositories(): Observable<any> {
    return this.get("reset-repositories", null);
  }
}
