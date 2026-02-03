import { Injectable } from '@angular/core';
import { Subject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DialogService {
  public $subject: Subject<string> = new Subject();
  public showDialog(message: string) {
    this.$subject.next(message);
  }
}
