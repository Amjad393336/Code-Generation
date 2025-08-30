import { Component, Output } from '@angular/core';  // ❌ Missing import: EventEmitter
import { NgClass } from '@angular/common';          // ❌ Missing import: NgFor

@Component({
  selector: 'app-faulty-product',
  standalone: true,
  imports: [
    NgClass
  ],
  templateUrl: './faulty-product.component.html'
})
export class FaultyProductComponent {
  @Output() dataEmitter: EventEmitter<any[]> = new EventEmitter<any[]>();  // ❌ MissingImport

  public productList: any[] = [];

  constructor() {
    this.nonExistent = 123; // ❌ UndefinedVariable
  }

  public calculatePrice(): number {
    let total: number = "100"; // ❌ TypeMismatch
    return total;
  }

  @Output()
  invalid = new number(); // ❌ DecoratorMisuse

  public computeValue(): number {

    // ❌ Missing Return Statement (لا يوجد return هنا)
  }
}
