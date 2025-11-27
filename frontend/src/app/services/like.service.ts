import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, BehaviorSubject, tap } from 'rxjs';
import { Exercise } from '../models/exercise.model';
@Injectable({
  providedIn: 'root'
})
export class LikeService {
  private apiUrl = 'http://localhost:8080/api/likes';

  // BehaviorSubject pour stocker l'ensemble des IDs aimés
  // C'est un "Set" pour une vérification rapide (ex: likedIds.has(51))
  private likedIdsSet = new BehaviorSubject<Set<number>>(new Set());
  public likedIds$ = this.likedIdsSet.asObservable();

  constructor(private http: HttpClient) { }

  // Appelé au chargement pour remplir le Set
  fetchMyLikes(): Observable<number[]> {
    return this.http.get<number[]>(`${this.apiUrl}/my-likes`).pipe(
      tap(ids => {
        this.likedIdsSet.next(new Set(ids));
      })
    );
  }

  // Aimer un exercice
  likeExercise(exerciseId: number): Observable<any> {
    return this.http.post(`${this.apiUrl}/${exerciseId}`, {}).pipe(
      tap(() => {
        const currentSet = this.likedIdsSet.getValue();
        currentSet.add(exerciseId);
        this.likedIdsSet.next(currentSet);
      })
    );
  }

  // Ne plus aimer un exercice
  unlikeExercise(exerciseId: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${exerciseId}`).pipe(
      tap(() => {
        const currentSet = this.likedIdsSet.getValue();
        currentSet.delete(exerciseId);
        this.likedIdsSet.next(currentSet);
      })
    );
  }

  // Vérification instantanée (synchrone)
  isLiked(exerciseId: number): boolean {
    return this.likedIdsSet.getValue().has(exerciseId);
  }

  getMyLikedExercises(): Observable<Exercise[]> {
    return this.http.get<Exercise[]>(`${this.apiUrl}/my-liked-exercises`);
  }
}