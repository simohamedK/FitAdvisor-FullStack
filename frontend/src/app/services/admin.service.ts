import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../models/user.model'; 


@Injectable({
  providedIn: 'root'
})
export class AdminService {
  
  private apiUrl = 'http://localhost:8080/api/admin';
  
  constructor(private http: HttpClient) { }

  getStats(): Observable<any> {
    // Appelle GET /api/admin/stats
    return this.http.get<any>(`${this.apiUrl}/stats`);
  }

  getAllUsers(): Observable<User[]> {
    // 3. Mettre à jour ce chemin
    return this.http.get<User[]>(`${this.apiUrl}/users`);
  }

  createUser(user: any): Observable<User> {
    return this.http.post<User>(`${this.apiUrl}/users`, user);
  }
  
  updateUser(id: number, user: any): Observable<User> {
    return this.http.put<User>(`${this.apiUrl}/users/${id}`, user);
  }

  deleteUser(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/users/${id}`);
  }
}