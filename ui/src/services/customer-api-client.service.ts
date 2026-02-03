import { Injectable } from '@angular/core';
import { ApiClientService } from './api-client.service';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { DialogService } from './dialog.service';

@Injectable({
  providedIn: 'root'
})
export class CustomerApiClientService extends ApiClientService {
  constructor(httpClient: HttpClient, dialogService: DialogService) {
    super("customer", httpClient, dialogService);
  }

  public makeCustomer(account: string, firstName: string, lastName: string, phone: string,
                      rating: number, credit: number): Observable<any> {
    return this.post("make-customer", { account, firstName, lastName, phone, rating, credit });
  }

  public displayCustomers(): Observable<any> {
    return this.get("display-customers", null);
  }
}
