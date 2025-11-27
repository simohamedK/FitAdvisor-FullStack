import { Component } from '@angular/core';
import { NavbarComponent } from "../navbar.component/navbar.component";
import { AppRoutingModule } from "../../app-routing.module";
import { RouterOutlet } from '@angular/router';


@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    RouterOutlet, 
    NavbarComponent
  ],
  templateUrl: './app.component.html',
})
export class AppComponent {
  title = 'fitadvisor-frontend';
}