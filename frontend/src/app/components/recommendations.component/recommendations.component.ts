import { Component, OnInit } from '@angular/core';
import { Exercise } from '../../models/exercise.model';
import { CommonModule } from '@angular/common';

// 1. Importer tout ce qui est nécessaire
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { RecommendationService } from '../../services/recommendation.service';
import { HistoryService } from '../../services/history.service';
import { AuthService } from '../../services/auth.service';
import { LikeService } from '../../services/like.service'; // Importer le LikeService
import { Observable } from 'rxjs';
import { RatingService } from '../../services/rating.service';

@Component({
  selector: 'app-recommendations',
  standalone: true,
  imports: [
    CommonModule,           // Pour *ngIf, *ngFor, | slice, | titlecase
    RouterLink,           // Pour routerLink="/profile"
    ReactiveFormsModule   // Pour le formulaire du modal
  ],
  templateUrl: './recommendations.component.html',
  styleUrls: ['./recommendations.component.css'] // Optionnel, si vous avez du style
})
export class RecommendationsComponent implements OnInit {
  
  recommendations: Exercise[] = [];
  isLoading = true;

  // Variables pour le journal
  isAuthenticated$: Observable<boolean>;
  logForm: FormGroup;
  selectedExercise: Exercise | null = null; // Pour le modal "Terminé !"
  logSuccessMessage: string | null = null;
  logErrorMessage: string | null = null;
  
  // Variable pour le modal "Détails"
  detailedExercise: Exercise | null = null;

  hoverRating: number = 0;

  constructor(
    private recommendationService: RecommendationService,
    private historyService: HistoryService,
    private authService: AuthService,
    public ratingService: RatingService,
    public likeService: LikeService, // Injecter et rendre public
    private fb: FormBuilder
  ) {
    this.isAuthenticated$ = this.authService.isAuthenticated;

    // Initialiser le formulaire pour le "journal"
    this.logForm = this.fb.group({
      performance: ['', Validators.required],
      feedback: ['']
    });
  }

  ngOnInit(): void {
    // Charger les recommandations
    this.recommendationService.getRecommendations().subscribe({
      next: (data) => {
        this.recommendations = data;
        this.isLoading = false;
      },
      error: (err) => {
        console.error(err);
        this.isLoading = false;
      }
    });

    // Charger les "likes" de l'utilisateur (s'il est connecté)
    // Pas besoin de vérifier 'isAuthenticated$' ici car le guard de la route le fait déjà
    this.likeService.fetchMyLikes().subscribe();
    this.ratingService.fetchMyRatings().subscribe();
  }

  // --- Méthodes pour le Modal "Journal" ---

  openLogModal(exercise: Exercise): void {
    this.selectedExercise = exercise;
    this.logSuccessMessage = null;
    this.logErrorMessage = null;
    this.logForm.reset();
  }

  onLogSubmit(): void {
    if (this.logForm.invalid || !this.selectedExercise) {
      this.logErrorMessage = "Le champ 'Performance' est obligatoire.";
      return;
    }

    const logData = {
      exerciseId: this.selectedExercise.id,
      performance: this.logForm.value.performance,
      feedback: this.logForm.value.feedback
    };

    this.historyService.addHistoryEntry(logData).subscribe({
      next: () => {
        this.logSuccessMessage = "Séance enregistrée avec succès !";
        this.logErrorMessage = null;
        this.logForm.reset();
      },
      error: (err) => {
        this.logErrorMessage = "Erreur lors de l'enregistrement.";
        console.error(err);
      }
    });
  }

  // --- Méthode pour le Modal "Détails" ---

  showDetails(exercise: Exercise): void {
    this.detailedExercise = exercise;
  }

  // --- Méthode pour le "Like" ---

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