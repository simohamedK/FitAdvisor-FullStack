// src/app/components/navbar/navbar.component.ts

import { Component } from '@angular/core';
import { Observable } from 'rxjs';
import { AuthService } from '../../services/auth.service';
import { RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { map } from 'rxjs/operators'; 

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [
    RouterLink,
    CommonModule
  ],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent {
  isAuthenticated$: Observable<boolean>;
  isAdmin$: Observable<boolean>; //

  constructor(private authService: AuthService) {
    this.isAuthenticated$ = this.authService.isAuthenticated;

    // Logique pour vérifier si le rôle est 'ADMIN'
    this.isAdmin$ = this.authService.userRole$.pipe(
      map(role => role === 'ADMIN')
    );
  }

  logout() {
    this.authService.logout();
  }
}