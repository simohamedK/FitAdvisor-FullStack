export interface Exercise {
  id: number;
  name: string;
  objectif: string;
  niveau: string;
  muscle: string;
  category: string;
  description: string;
  imageUrl: string; // En TypeScript, on utilise camelCase, ce qui correspond à image_url en SQL
  averageRating: number; // Note moyenne optionnelle
  totalRatings: number; // Nombre total de votes optionnel
}