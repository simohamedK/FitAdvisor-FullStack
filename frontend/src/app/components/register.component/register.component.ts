// src/app/pages/register/register.component.ts
import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  
  // 2. AJOUTEZ CES LIGNES
  standalone: true,
  imports: [
    CommonModule,         // Ajoute *ngIf, *ngFor, | titlecase, | slice
    ReactiveFormsModule   // Ajoute [formGroup], formControlName
  ]
})
export class RegisterComponent {
  registerForm: FormGroup;
  errorMessage: string | null = null;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.registerForm = this.fb.group({
      name: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

  onSubmit() {
    if (this.registerForm.invalid) {
      return;
    }
    
    this.errorMessage = null;
    this.authService.register(this.registerForm.value).subscribe({
      next: () => {
        this.router.navigate(['/profile']); // Rediriger vers le profil pour le compléter
      },
      error: (err) => {
        this.errorMessage = 'Erreur lors de l\'inscription. Cet email est peut-être déjà pris.';
        console.error(err);
      }
    });
  }
}