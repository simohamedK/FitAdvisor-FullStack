import { Exercise } from './exercise.model';
export interface ProgramWorkout {
  id: number;
  exercise: Exercise; // Le backend joint l'objet Exercice complet
  dayNumber: number;
  sets: string;
  reps: string;
}