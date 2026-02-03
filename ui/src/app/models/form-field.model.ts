import { FormControl } from "@angular/forms";

export class FormField{
    constructor(
        public id: string,
        public controlName: string,
        public type: string,
        public label: string,
        public control: FormControl){}
}