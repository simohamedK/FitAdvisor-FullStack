// src/app/services/admin.guard.ts

import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from './auth.service';
import { map, take } from 'rxjs/operators';

export const AdminGuard: CanActivateFn = (route, state) => {
  
  const authService = inject(AuthService);
  const router = inject(Router);

  return authService.userRole$.pipe(
    take(1),
    map(role => {
      if (role === 'ADMIN') {
        return true; // Autorisé
      }
      
      // Pas admin ? Rediriger vers l'accueil
      router.navigate(['/']);
      return false;
    })
  );
};