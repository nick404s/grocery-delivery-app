import { FormGroup } from '@angular/forms';
import { FormField } from 'src/app/models/form-field.model';

export abstract class CommandFormComponent{
  protected title: string = "untitled";
  protected id: string = "id";
  
  public formGroup: FormGroup = {} as FormGroup;
  public commandResult: string = '';
  public validationErrors: string = '';
  public fields: FormField[] = [];

  constructor(fields: FormField[]) {
    this.fields = fields;
    const controls = fields.reduce((obj, item) => Object.assign(obj, { [item.controlName]: item.control }), {});
    this.formGroup = new FormGroup(controls);
  }

  abstract sendCommand(): void;

  protected getControlValue(name: string): any {
    return this.formGroup.controls[name].value;
  }

  protected onSubmit() {
    this.cleanValidationErrors();

    if (!this.formGroup.valid) {
      this.extractFormValidationErrors();
      return;
    }

    this.sendCommand();
  }

  protected extractFormValidationErrors() {
    Object.keys(this.formGroup.controls).forEach(controlName => {
      const controlErrors = this.formGroup.get(controlName)!.errors;

      if (controlErrors != null) {
        Object.keys(controlErrors).forEach(errorKey => {
          const error = controlErrors[errorKey];
          this.validationErrors = `Field '${controlName}' : ${errorKey} = ${JSON.stringify(error)}`;
        });
      }
    });
  }

  protected cleanValidationErrors() {
    this.validationErrors = '';
  }
}
