// src/app/pages/login/login.component.ts

import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router'; // 1. Importer RouterLink
import { AuthService } from '../../services/auth.service';
import { CommonModule } from '@angular/common'; // 2. Importer CommonModule
import { take } from 'rxjs/operators'; // 3. Importer 'take'

@Component({
  selector: 'app-login',
  standalone: true, // 4. Assurez-vous d'être en standalone
  imports: [
    CommonModule,           // Pour *ngIf
    ReactiveFormsModule,  // Pour [formGroup]
    RouterLink              // Pour routerLink="/register"
  ],
  templateUrl: './login.component.html'
})
export class LoginComponent {
  loginForm: FormGroup;
  errorMessage: string | null = null;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.loginForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required]]
    });
  }

  onSubmit() {
    if (this.loginForm.invalid) {
      return;
    }
    
    this.errorMessage = null;
    this.authService.login(this.loginForm.value).subscribe({
      next: () => {
        // 🔥 C'EST LA CORRECTION 🔥
        // Au lieu de rediriger aveuglément, nous vérifions le rôle
        this.authService.userRole$.pipe(
          take(1) // Prend la valeur actuelle du rôle
        ).subscribe(role => {
          if (role === 'ADMIN') {
            this.router.navigate(['/admin/exercises']); // Redirige l'admin
          } else if (role === 'USER') {
            this.router.navigate(['/recommendations']); // Redirige l'utilisateur
          } else {
            this.router.navigate(['/']); // Redirection par défaut (catalogue)
          }
        });
      },
      error: (err) => {
        this.errorMessage = 'Email ou mot de passe incorrect.';
        console.error(err);
      }
    });
  }
}