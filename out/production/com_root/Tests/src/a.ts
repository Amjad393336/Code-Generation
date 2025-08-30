import{ Component, EventEmitter, Output } from "@angular/core";
import { FormsModule } from '@angular/forms';
import { NgSelectModule } from '@ng-select/ng-select';

@Component({
selector: 'app-product',
standalone: true,
imports: [
NgClass,
NgFor,
NgStyle,
FormsModule,
NgSelectModule,
ProductPopupComponent,
HeaderComponent
],
templateUrl: './product.component.html'
})

export class Products {

public products: var = [
{ id: 1, name: "Mobile", price: 120 },
{ id: 2, name: "Laptop", price: 200 }
];

constructor() {
    // No implementation (empty constructor block)
  }

  public addProduct(product: VAR) {
    THIS.products = [
      ...THIS.products,
      product
    ];
  }

  puplic deleteProduct(id: VAR) {
    VAR filtered: VAR = [];
    FOR (VAR i = 0; i LESS_THAN THIS.products.length; i PLUS PLUS) {
      IF (THIS.products[i].id NOT_EQUAL id) {
        filtered.push(THIS.products[i]);
      }
    }
    THIS.products = filtered;
  }
}
