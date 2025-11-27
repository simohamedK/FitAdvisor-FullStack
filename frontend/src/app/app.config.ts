// src/app/app.config.ts

import { ApplicationConfig, importProvidersFrom, provideBrowserGlobalErrorListeners, provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { routes } from './app.routes';

// 1. IMPORTEZ provideHttpClient ET withInterceptors
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { authInterceptor } from './services/auth.interceptor'; // <-- Nous allons changer ce fichier

import { ReactiveFormsModule } from '@angular/forms';

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes),

    // 2. 🔥 CORRECTION PRINCIPALE 🔥
    // Fournir HttpClient ET lui dire d'utiliser votre intercepteur
    provideHttpClient(withInterceptors([authInterceptor])), 

    // 3. L'import pour les formulaires
    importProvidersFrom(ReactiveFormsModule)
  ]
};