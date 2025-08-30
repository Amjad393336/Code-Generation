import { Routes } from '@angular/router';
import { HomeComponent } from './home/home';
import { AddProductComponent } from './add-product/add-product';
import { ProductListComponent } from './product-list/product-list';
import { ProductDetailsComponent } from './product-details/product-details';
import { EditProductComponent } from './edit-product/edit-product';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'add-product', component: AddProductComponent },
  { path: 'product-list', component: ProductListComponent },
  { path: 'product-details/:id', component: ProductDetailsComponent },
  { path: 'edit-product/:id', component: EditProductComponent },
];
