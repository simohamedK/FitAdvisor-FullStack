import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, BehaviorSubject, tap } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class RatingService {
  private apiUrl = 'http://localhost:8080/api/ratings';

  // Stocke les notes de l'utilisateur : Map<exerciseId, rating>
  private myRatingsMap = new BehaviorSubject<Map<number, number>>(new Map());
  public myRatings$ = this.myRatingsMap.asObservable();

  constructor(private http: HttpClient) { }

  // Charger toutes mes notes
  fetchMyRatings(): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/my-ratings`).pipe(
      tap((ratings: { [key: number]: number }) => {
        // Convertir l'objet JSON en une Map
        this.myRatingsMap.next(new Map(Object.entries(ratings).map(([k, v]) => [Number(k), v])));
      })
    );
  }

  // Soumettre une note
  submitRating(exerciseId: number, rating: number): Observable<any> {
    return this.http.post(this.apiUrl, { exerciseId, rating }).pipe(
      tap(() => {
        // Mettre à jour notre Map locale
        const currentMap = this.myRatingsMap.getValue();
        currentMap.set(exerciseId, rating);
        this.myRatingsMap.next(currentMap);
      })
    );
  }

  // Obtenir ma note pour un exercice (synchrone)
  getMyRating(exerciseId: number): number {
    return this.myRatingsMap.getValue().get(exerciseId) || 0;
  }
}