// src/app/models/exercise.model.ts
export interface Exercise {
    id: number;
    name: string;
    objectif: string;
    niveau: string;
    muscle: string;
    category: string;
    description: string;
    imageUrl: string;
    averageRating: number; // Nouvelle propriété pour la note moyenne
    totalRatings: number;  // Nouvelle propriété pour le nombre total de votes
}