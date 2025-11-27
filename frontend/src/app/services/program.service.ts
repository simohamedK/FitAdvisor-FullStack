import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Program } from '../models/program.model';
import { ProgramWorkout } from '../models/program-workout.model';

@Injectable({
  providedIn: 'root'
})
export class ProgramService {
  private userApiUrl = 'http://localhost:8080/api/programs';
  private adminApiUrl = 'http://localhost:8080/api/admin/programs';

  constructor(private http: HttpClient) { }

  // --- Méthodes Utilisateur (Publiques) ---
  getAllPrograms(): Observable<Program[]> {
    return this.http.get<Program[]>(this.userApiUrl);
  }

  getProgramById(id: number): Observable<Program> {
    return this.http.get<Program>(`${this.userApiUrl}/${id}`);
  }

  // --- Méthodes Admin ---
  createProgram(program: { name: string, description: string, level: string }): Observable<Program> {
    return this.http.post<Program>(this.adminApiUrl, program);
  }
  
  updateProgram(id: number, program: { name: string, description: string, level: string }): Observable<Program> {
    return this.http.put<Program>(`${this.adminApiUrl}/${id}`, program);
  }

  deleteProgram(id: number): Observable<void> {
    return this.http.delete<void>(`${this.adminApiUrl}/${id}`);
  }

  // --- Méthodes Admin (Gestion des Workouts) ---
  
  addWorkoutToProgram(programId: number, workout: any): Observable<ProgramWorkout> {
    return this.http.post<ProgramWorkout>(`${this.adminApiUrl}/${programId}/workouts`, workout);
  }

  removeWorkoutFromProgram(workoutId: number): Observable<void> {
    return this.http.delete<void>(`${this.adminApiUrl}/workouts/${workoutId}`);
  }
}