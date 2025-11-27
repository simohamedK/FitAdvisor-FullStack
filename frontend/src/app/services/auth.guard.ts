// src/app/services/auth.guard.ts

import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from './auth.service';
import { map, take } from 'rxjs/operators';

// Renommé mentalement en "UserGuard"
export const AuthGuard: CanActivateFn = (route, state) => {
  
  const authService = inject(AuthService);
  const router = inject(Router);

  return authService.userRole$.pipe( // On vérifie le RÔLE
    take(1),
    map(role => {
      if (role === 'USER') { // Doit être "USER"
        return true; // Autorisé
      }
      
      // Pas "USER" ? Rediriger vers login ou accueil
      router.navigate(['/login']);
      return false;
    })
  );
};