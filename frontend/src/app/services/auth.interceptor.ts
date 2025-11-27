// src/app/services/auth.interceptor.ts

import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from './auth.service';

export const authInterceptor: HttpInterceptorFn = (request, next) => {
  
  const authService = inject(AuthService);
  const token = authService.getToken();

  if (token && !request.url.includes('/api/auth')) {
    const cloned = request.clone({
      headers: request.headers.set('Authorization', `Bearer ${token}`)
    });
    return next(cloned);
  }

  return next(request);
};