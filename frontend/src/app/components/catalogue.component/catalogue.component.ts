import { Component, OnInit } from '@angular/core';
import { ExerciseService } from '../../services/exercise.service';
import { Exercise } from '../../models/exercise.model';
import { CommonModule } from '@angular/common';
import { LikeService } from '../../services/like.service'; 
// 1. Importer tout ce qui est nécessaire
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { HistoryService } from '../../services/history.service';
import { AuthService } from '../../services/auth.service';
import { Observable } from 'rxjs';
import { RatingService } from '../../services/rating.service';

@Component({
  selector: 'app-catalogue',
  standalone: true,
  imports: [
    CommonModule,           // Pour *ngIf, *ngFor, | slice, | titlecase
    RouterLink,           // Pour routerLink="/login"
    ReactiveFormsModule   // Pour le formulaire du modal
  ],
  templateUrl: './catalogue.component.html'
})
export class CatalogueComponent implements OnInit {
  
  exercises: Exercise[] = [];
  isLoading = true;
  hoverRating: number = 0;

  // Variables pour le journal
  isAuthenticated$: Observable<boolean>;
  logForm: FormGroup;
  selectedExercise: Exercise | null = null; // Pour savoir quel exercice on ajoute
  logSuccessMessage: string | null = null;
  logErrorMessage: string | null = null;
  detailedExercise: Exercise | null = null;

  constructor(
    private exerciseService: ExerciseService,
    private historyService: HistoryService, // Injecter le service d'historique
    private authService: AuthService,     // Injecter le service d'authentification
    private fb: FormBuilder,               // Injecter le FormBuilder
    public ratingService: RatingService,
    public likeService: LikeService // 3. Injecter ET rendre public
  ) {
    this.isAuthenticated$ = this.authService.isAuthenticated;

    // Initialiser le formulaire pour le "journal"
    this.logForm = this.fb.group({
      performance: ['', Validators.required],
      feedback: ['']
    });
  }

  ngOnInit(): void {
    // Charger les exercices au démarrage
    this.exerciseService.getAllExercises().subscribe({
      next: (data) => {
        this.exercises = data;
        this.isLoading = false;
      },
      error: (err) => {
        console.error(err);
        this.isLoading = false;
      }
    });
    if (this.authService.getToken()) {
      this.likeService.fetchMyLikes().subscribe();
      this.ratingService.fetchMyRatings().subscribe();
    }
  }

  /**
   * Appelé par le bouton "Terminé !"
   * Ouvre le pop-up (modal) et stocke l'exercice sélectionné
   */
  openLogModal(exercise: Exercise): void {
    this.selectedExercise = exercise;
    this.logSuccessMessage = null;
    this.logErrorMessage = null;
    this.logForm.reset(); // Vider le formulaire
  }

  
  /**
   * Appelé par la soumission du formulaire dans le pop-up
   */
  onLogSubmit(): void {
    if (this.logForm.invalid || !this.selectedExercise) {
      this.logErrorMessage = "Le champ 'Performance' est obligatoire.";
      return;
    }
    // Préparer les données pour le backend
    const logData = {
      exerciseId: this.selectedExercise.id,
      performance: this.logForm.value.performance,
      feedback: this.logForm.value.feedback
    };

    // Appeler le service d'historique
    this.historyService.addHistoryEntry(logData).subscribe({
      next: () => {
        this.logSuccessMessage = "Séance enregistrée avec succès !";
        this.logErrorMessage = null;
        this.logForm.reset();
        // Optionnel : fermer le modal (Bootstrap le fait parfois mal)
        // const modalElement = document.getElementById('logWorkoutModal');
        // const modal = bootstrap.Modal.getInstance(modalElement);
        // modal.hide();
      },
      error: (err) => {
        this.logErrorMessage = "Erreur lors de l'enregistrement. (Êtes-vous bien connecté ?)";
        console.error(err);
      }
    });
  }

  toggleLike(exerciseId: number): void {
      if (this.likeService.isLiked(exerciseId)) {
        // S'il est déjà aimé -> "unlike"
        this.likeService.unlikeExercise(exerciseId).subscribe();
      } else {
        // S'il n'est pas aimé -> "like"
        this.likeService.likeExercise(exerciseId).subscribe();
      }
    }

  showDetails(exercise: Exercise): void {
    this.detailedExercise = exercise;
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