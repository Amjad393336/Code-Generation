import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-my-test',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './my-test.component.html'
})
export class MyTestComponent {
  @Input() userId: string;
  @Input() isAdmin: boolean = false;

  @Output() loaded: EventEmitter<void> = new EventEmitter<void>();

  constructor() {}

  ngOnInit(): void {
    // نقطة الدخول: لا مشاكل هنا
  }

  public toggleAdmin(): void {
    // جسم فارغ لتجنّب أخطاء الـ grammar
  }

  public greet(name: string): string {
    return "Hello " + name;
  }
}
