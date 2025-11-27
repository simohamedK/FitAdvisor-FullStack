// src/app/services/auth.service.ts

import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, BehaviorSubject } from 'rxjs';
import { tap } from 'rxjs/operators';
import { Router } from '@angular/router';
import { jwtDecode } from 'jwt-decode'; 

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = 'http://localhost:8080/api/auth';
  
  // Suivi de l'état de connexion
  private authState = new BehaviorSubject<boolean>(this.hasToken());
  public isAuthenticated = this.authState.asObservable();

  // Suivi du RÔLE
  private userRole = new BehaviorSubject<string | null>(localStorage.getItem('userRole'));
  public userRole$ = this.userRole.asObservable();

  constructor(private http: HttpClient, private router: Router) {
    // Vérifier le token au démarrage
    if (!this.hasToken()) {
      localStorage.removeItem('userRole');
      this.userRole.next(null);
    }
  }

  register(registerRequest: any): Observable<string> {
    return this.http.post(`${this.apiUrl}/register`, registerRequest, { responseType: 'text' })
      .pipe(
        tap(token => this.storeToken(token))
      );
  }

  login(authRequest: any): Observable<string> {
    return this.http.post(`${this.apiUrl}/login`, authRequest, { responseType: 'text' })
      .pipe(
        tap(token => this.storeToken(token))
      );
  }

  private storeToken(token: string) {
    localStorage.setItem('authToken', token);
    this.authState.next(true);
    
    //Décoder le token pour extraire et stocker le rôle
    try {
      const decodedToken: any = jwtDecode(token);
      const role = decodedToken.role; // Le "claim" que nous avons ajouté au backend
      
      localStorage.setItem('userRole', role);
      this.userRole.next(role); // Émettre le nouveau rôle
    } catch (e) {
      console.error("Impossible de décoder le token", e);
      this.logout(); // Si le token est invalide, déconnecter
    }
  }

  getToken(): string | null {
    return localStorage.getItem('authToken');
  }

  private hasToken(): boolean {
    return !!this.getToken();
  }

  logout() {
    // Vider tout
    localStorage.removeItem('authToken');
    localStorage.removeItem('userRole'); // Vider le rôle
    this.authState.next(false);
    this.userRole.next(null); // Vider le rôle
    this.router.navigate(['/login']);
  }
}