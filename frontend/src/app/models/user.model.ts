// src/app/models/user.model.ts
export interface User {
    id: number;
    email: string;
    name: string;
    role: 'USER' | 'ADMIN';
    objectif?: string;
    niveau?: string;
    poids?: number;
    taille?: number;
}