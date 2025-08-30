import { Component, EventEmitter, Output } from '@angular/core';

@Component({
  selector: 'app-sample',
  standalone: true,
  imports: [],
  templateUrl: './sample.component.html'
})
export class SampleComponent {

  @Output() eventEmitter: EventEmitter<string> = new EventEmitter<string>();

  public sampleVar: number = 42;

  constructor() {}

  ngOnInit(): void {
    // حذفنا تثبيت قيمة "Welcome" حتى لا يُطبع Type Mismatch
    let message;
  }

  public greet(user: string): string {
    return "Hello " + user;
  }

  public doNothing(): void {
    // empty method body
  }
}
