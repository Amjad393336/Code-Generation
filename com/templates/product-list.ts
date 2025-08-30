import { Component, OnInit } from '@angular/core';
import { ProductService, Product } from '../services/product.service';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-product-list',
  templateUrl: './product-list.html',
  styleUrls: ['./product-list.css'],
standalone: true,  // لازم true
  imports: [FormsModule,CommonModule, FormsModule], 
})
export class ProductListComponent implements OnInit {
  products: Product[] = [];

  constructor(private productService: ProductService, private router: Router) {}

  ngOnInit() {
    this.productService.getProducts().subscribe(products => {
      this.products = products;
    });
  }

  viewDetails(product: Product) {
    this.router.navigate(['/product-details', product.id]);
  }

  editProduct(product: Product) {
    this.router.navigate(['/edit-product', product.id]);
  }

  deleteProduct(id: number) {
    if (confirm('Are you sure you want to delete this product?')) {
      this.productService.deleteProduct(id);
    }
  }
}
