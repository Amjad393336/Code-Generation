import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';

export interface Product {
  id: number;
  name: string;
  image: string;
  description: string;
  price?: number;
  category?: string;
}

@Injectable({
  providedIn: 'root'
})
export class ProductService {
 private products: Product[] = [
  {
    id: 1,
    name: 'Laptop',
    image: 'assets/images/lap.png',  
    description: 'Super fast laptop',
    price: 1500,
    category: 'Electronics'
  },
  {
    id: 2,
    name: 'Smartphone',
    image: 'assets/images/phone.jpg',
    description: 'Latest smartphone model',
    price: 800,
    category: 'Electronics'
  }
];


  private productsSubject = new BehaviorSubject<Product[]>(this.products);

  getProducts(): Observable<Product[]> {
    return this.productsSubject.asObservable();
  }

  getProductById(id: number): Product | undefined {
    return this.products.find(p => p.id === id);
  }

  addProduct(product: Product): void {
    product.id = this.getNextId();
    this.products.push(product);
    this.productsSubject.next(this.products);
  }

  updateProduct(updated: Product): void {
    const index = this.products.findIndex(p => p.id === updated.id);
    if (index !== -1) {
      this.products[index] = updated;
      this.productsSubject.next(this.products);
    }
  }

  deleteProduct(id: number): void {
    this.products = this.products.filter(p => p.id !== id);
    this.productsSubject.next(this.products);
  }

  private getNextId(): number {
    return this.products.length > 0 ? Math.max(...this.products.map(p => p.id)) + 1 : 1;
  }
}
