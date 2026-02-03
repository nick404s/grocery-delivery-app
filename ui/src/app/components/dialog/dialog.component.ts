import { Component, OnInit, ViewChild } from '@angular/core';
import { DialogService } from 'src/services/dialog.service';

declare var window: any;

@Component({
  selector: 'app-dialog',
  templateUrl: './dialog.component.html',
  styleUrls: ['./dialog.component.css']
})
export class DialogComponent implements OnInit {
  public message: string = '';
  public visible: boolean = false;
  public formModal: any;

  constructor(private service: DialogService) { }

  ngOnInit(): void {
    this.formModal = new window.bootstrap.Modal(
      document.getElementById('alert-dialog')
    );

    this.service.$subject.subscribe(m => {
      this.message = m;
      this.formModal.show();
    })
  }

  close() {
    this.formModal.hide();
  }
}
