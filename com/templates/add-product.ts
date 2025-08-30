import { Component } from '@angular/core';
import { ProductService } from '../services/product.service';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-add-product',
   standalone: true,

  imports: [FormsModule,CommonModule, FormsModule],

  templateUrl: './add-product.html',
    styleUrls: './add-product.css',
})

export class AddProductComponent {
  name = '';
  image = '';
  description = '';
  price!: number;
  category = '';

  constructor(private productService: ProductService, private router: Router) {}

  addProduct() {
    const product = {
      id: 0, // سيُولد تلقائيًا في الخدمة
      name: this.name,
      image: this.image,
      description: this.description,
      price: this.price,
      category: this.category
    };
    this.productService.addProduct(product);
    this.router.navigate(['/product-list']);
  }
}
