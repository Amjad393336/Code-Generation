import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ProductService, Product } from '../services/product.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-edit-product',
  templateUrl: './edit-product.html',
  styleUrls: ['./edit-product.css'],
  standalone: true,  // لازم true
  imports: [FormsModule,CommonModule, FormsModule]
})
export class EditProductComponent implements OnInit {
  editedProduct?: Product;

  constructor(private route: ActivatedRoute, private productService: ProductService, private router: Router) {}

 ngOnInit() {
  const id = Number(this.route.snapshot.paramMap.get('id'));
  const product = this.productService.getProductById(id);

  if (product) {
    this.editedProduct = { ...product };
  } else {
    // إذا ما لقى المنتج، رجع المستخدم للصفحة الرئيسية أو عرض رسالة
    this.router.navigate(['/product-list']);
  }
}


  save() {
    if (this.editedProduct) {
      this.productService.updateProduct(this.editedProduct);
      this.router.navigate(['/product-list']);
    }
  }
}
