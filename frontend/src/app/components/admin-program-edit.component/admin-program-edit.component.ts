import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

import { ProgramService } from '../../services/program.service';
import { ExerciseService } from '../../services/exercise.service'; // Pour la liste des exercices
import { Program } from '../../models/program.model';
import { Exercise } from '../../models/exercise.model';

@Component({
  selector: 'app-admin-program-edit',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './admin-program-edit.component.html'
})
export class AdminProgramEditComponent implements OnInit {
  program: Program | null = null;
  programForm: FormGroup;
  workoutForm: FormGroup;
  allExercises: Exercise[] = []; // Liste de tous les exercices pour le <select>
  isLoading = true;
  
  niveaux = ['débutant', 'intermédiaire', 'avancé'];

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private fb: FormBuilder,
    private programService: ProgramService,
    private exerciseService: ExerciseService // Injecter
  ) {
    // Formulaire pour les détails du programme
    this.programForm = this.fb.group({
      name: ['', Validators.required],
      description: [''],
      level: ['débutant', Validators.required]
    });
    
    // Formulaire pour ajouter un nouvel exercice
    this.workoutForm = this.fb.group({
      exerciseId: [null, Validators.required],
      dayNumber: [1, Validators.required],
      sets: ['3', Validators.required],
      reps: ['10', Validators.required]
    });
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      // 1. Charger le programme à éditer
      this.programService.getProgramById(+id).subscribe(data => {
        this.program = data;
        this.programForm.patchValue(data); // Remplir le formulaire
        this.isLoading = false;
      });

      // 2. Charger TOUS les exercices pour le <select>
      this.exerciseService.getAllExercises().subscribe(data => {
        this.allExercises = data;
      });
    }
  }

  // Mettre à jour les détails du programme (Nom, Description...)
  onUpdateProgramDetails(): void {
    if (this.programForm.invalid || !this.program) return;
    
    this.programService.updateProgram(this.program.id, this.programForm.value).subscribe(updatedProgram => {
      this.program!.name = updatedProgram.name;
      this.program!.description = updatedProgram.description;
      this.program!.level = updatedProgram.level;
    });
  }

  // Ajouter un exercice au programme
  onAddWorkout(): void {
    if (this.workoutForm.invalid || !this.program) return;
    
    this.programService.addWorkoutToProgram(this.program.id, this.workoutForm.value).subscribe(newWorkout => {
      this.program?.workouts.push(newWorkout); // Ajoute à la liste affichée
      this.workoutForm.reset({ dayNumber: 1, sets: '3', reps: '10' });
    });
  }

  // Supprimer un exercice du programme
  onRemoveWorkout(workoutId: number): void {
    if (!this.program) return;
    
    this.programService.removeWorkoutFromProgram(workoutId).subscribe(() => {
      // Retire de la liste affichée
      this.program!.workouts = this.program!.workouts.filter(w => w.id !== workoutId);
    });
  }
}