import { Component, OnInit } from '@angular/core';
import { Exercise } from '../../models/exercise.model';
import { CommonModule } from '@angular/common';

// Importer tout ce qui est nécessaire pour les cartes et les modals
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { HistoryService } from '../../services/history.service';
import { AuthService } from '../../services/auth.service';
import { LikeService } from '../../services/like.service';
import { Observable } from 'rxjs';
import { RatingService } from '../../services/rating.service';

@Component({
  selector: 'app-liked-exercises',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule
  ],
  templateUrl: './liked-exercises.component.html'
})
export class LikedExercisesComponent implements OnInit {
  
  likedExercises: Exercise[] = []; // La liste des exercices aimés
  isLoading = true;

  // Variables pour les modals (identiques aux autres pages)
  isAuthenticated$: Observable<boolean>;
  logForm: FormGroup;
  selectedExercise: Exercise | null = null;
  logSuccessMessage: string | null = null;
  logErrorMessage: string | null = null;
  detailedExercise: Exercise | null = null;
  hoverRating: number = 0;

  constructor(
    private historyService: HistoryService,
    private authService: AuthService,
    public likeService: LikeService, // Injecter et rendre public pour les cœurs
    public ratingService: RatingService,
    private fb: FormBuilder
  ) {
    this.isAuthenticated$ = this.authService.isAuthenticated;
    this.logForm = this.fb.group({
      performance: ['', Validators.required],
      feedback: ['']
    });
  }

  ngOnInit(): void {
    // Appeler la nouvelle méthode du service
    this.likeService.getMyLikedExercises().subscribe({
      next: (data) => {
        this.likedExercises = data;
        this.isLoading = false;
      },
      error: (err) => {
        console.error(err);
        this.isLoading = false;
      }
    });

    // je charge aussi l'état des "likes" pour que les cœurs soient rouges
    this.likeService.fetchMyLikes().subscribe();
    this.ratingService.fetchMyRatings().subscribe();
  }


  openLogModal(exercise: Exercise): void {
    this.selectedExercise = exercise;
    this.logSuccessMessage = null;
    this.logErrorMessage = null;
    this.logForm.reset();
  }

  onLogSubmit(): void {
    if (this.logForm.invalid || !this.selectedExercise) { /* ... */ return; }
    const logData = {
      exerciseId: this.selectedExercise.id,
      performance: this.logForm.value.performance,
      feedback: this.logForm.value.feedback
    };
    this.historyService.addHistoryEntry(logData).subscribe({
      next: () => { this.logSuccessMessage = "Séance enregistrée !"; this.logForm.reset(); },
      error: (err) => { this.logErrorMessage = "Erreur."; console.error(err); }
    });
  }

  showDetails(exercise: Exercise): void {
    this.detailedExercise = exercise;
  }

  toggleLike(exerciseId: number): void {
    if (this.likeService.isLiked(exerciseId)) {
      this.likeService.unlikeExercise(exerciseId).subscribe();
    } else {
      this.likeService.likeExercise(exerciseId).subscribe();
    }
  }
  setRating(exerciseId: number, rating: number): void {
    this.ratingService.submitRating(exerciseId, rating).subscribe(() => {
      // Optionnel : recharger l'exercice pour voir la note moyenne mise à jour
      // ou simplement faire confiance au front
    });
  }

  setHoverRating(rating: number): void {
    this.hoverRating = rating;
  }
}