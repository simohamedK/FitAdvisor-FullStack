import { ProgramWorkout } from './program-workout.model';
export interface Program {
  id: number;
  name: string;
  description: string;
  level: 'débutant' | 'intermédiaire' | 'avancé';
  workouts: ProgramWorkout[]; // Le backend joint la liste des workouts
}