// src/app/pages/admin-exercises/admin-exercises.component.ts
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ExerciseService } from '../../services/exercise.service';
import { Exercise } from '../../models/exercise.model';

// 1. IMPORTEZ LES MODULES NÉCESSAIRES
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-admin-exercises',
  templateUrl: './admin-exercises.component.html',
  // 2. AJOUTEZ CES LIGNES
  standalone: true,
  imports: [
    CommonModule,         // Ajoute *ngIf, *ngFor, | titlecase, | slice
    ReactiveFormsModule   // Ajoute [formGroup], formControlName
  ]
})
export class AdminExercisesComponent implements OnInit {
  exercises: Exercise[] = [];
  exerciseForm: FormGroup;
  isLoading = true;
  isEditing = false;
  currentExerciseId: number | null = null;

  // Options
  objectifs = ['prise de masse', 'perte de poids', 'maintien'];
  niveaux = ['débutant', 'intermédiaire', 'avancé'];

  constructor(
    private fb: FormBuilder,
    private exerciseService: ExerciseService
  ) {
    this.exerciseForm = this.fb.group({
      name: ['', Validators.required],
      description: [''],
      imageUrl: [''],
      objectif: [null, Validators.required],
      niveau: [null, Validators.required],
      muscle: [''],
      category: ['']
    });
  }

  ngOnInit(): void {
    this.loadExercises();
  }

  loadExercises() {
    this.isLoading = true;
    this.exerciseService.getAllExercises().subscribe(data => {
      this.exercises = data;
      this.isLoading = false;
    });
  }

  onSubmit() {
    if (this.exerciseForm.invalid) return;

    const exerciseData = this.exerciseForm.value;

    if (this.isEditing && this.currentExerciseId) {
      // --- Mode UPDATE ---
      this.exerciseService.updateExercise(this.currentExerciseId, exerciseData).subscribe(() => {
        this.resetForm();
        this.loadExercises();
      });
    } else {
      // --- Mode CREATE ---
      this.exerciseService.createExercise(exerciseData).subscribe(() => {
        this.resetForm();
        this.loadExercises();
      });
    }
  }

  editExercise(exercise: Exercise) {
    this.isEditing = true;
    this.currentExerciseId = exercise.id;
    this.exerciseForm.patchValue(exercise);
  }

  deleteExercise(id: number) {
    if (confirm('Êtes-vous sûr de vouloir supprimer cet exercice ?')) {
      this.exerciseService.deleteExercise(id).subscribe(() => {
        this.loadExercises();
      });
    }
  }

  resetForm() {
    this.isEditing = false;
    this.currentExerciseId = null;
    this.exerciseForm.reset();
  }
}