import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';  // استورد RouterModule

@Component({
  selector: 'app-root',
  standalone: true,
   imports: [RouterModule]
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css'],
        // لازم تضيفها لأنك تستخدم bootstrapApplication
  // ضروري عشان تستخدم <router-outlet> وrouterLink
})
export class AppComponent {
  title = 'Products App';
}
