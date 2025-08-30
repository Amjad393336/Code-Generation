import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-home',
  templateUrl: './home.html',
  styleUrls: ['./home.css'],
standalone: true,  // لازم true
  imports: [FormsModule,CommonModule, FormsModule],})
export class HomeComponent {}
