import { HttpClient, HttpErrorResponse, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { EMPTY, Observable, catchError, of } from 'rxjs';
import { environment } from 'src/environments/environment';
import { DialogService } from './dialog.service';

@Injectable({
  providedIn: 'root'
})
export abstract class ApiClientService {
  protected baseUri: string;
  constructor(
    private route: string, 
    private httpClient: HttpClient, 
    private dialogService: DialogService) {
    this.baseUri = environment.api_base_uri;
  }

  protected post(action: string, params: any): Observable<any> {
    return this.httpClient.post(this.getUri(action), null, { headers: this.getHeaders(), responseType: 'text', params: params })
      .pipe(catchError((e, c) => this.handleError(e, c)));
  }

  protected get(action: string, params: any): Observable<any> {
    return this.httpClient.get(this.getUri(action), { headers: this.getHeaders(), responseType: 'text', params: params })
      .pipe(catchError((e, c) => this.handleError(e, c))) ;
  }

  private getUri(action: string){
    return `${this.baseUri}/${this.route}/${action}`;
  }

  private getHeaders(): HttpHeaders {
    return new HttpHeaders().set('Content-Type', 'text/plain; charset=utf-8');
  }

  private handleError(error: HttpErrorResponse, caught: Observable<string>) {
    if(error.status === 0){
      this.dialogService.showDialog(`Failed to connect to the backend server at ${this.baseUri}`);
      return of();
    }

    if(error.status == 500){
      return of(error.error);
    }

    const innerError = JSON.parse(error.error);
    this.dialogService.showDialog(`Error: ${innerError.error}, status: ${error.status}, path: ${innerError.path}, message: ${error.message}`);
    return of();
  }
}
