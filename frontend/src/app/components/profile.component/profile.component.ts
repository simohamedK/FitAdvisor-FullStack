// src/app/pages/profile/profile.component.tsimport { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { UserService } from '../../services/user.service';
import { User } from '../../models/user.model';

// 1. IMPORTEZ TOUT CE DONT VOUS AVEZ BESOIN
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms'; // Pour [ngValue]
import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-profile',
  standalone: true, // Important
  imports: [
    CommonModule,           // Pour *ngIf, *ngFor, | titlecase
    ReactiveFormsModule,  // Pour [formGroup], formControlName
    FormsModule             // Pour [ngValue] dans les <select>
  ],
  templateUrl: './profile.component.html'
})
export class ProfileComponent implements OnInit {
  profileForm: FormGroup;
  user: User | null = null;
  isLoading = true;
  successMessage: string | null = null;

  // Options pour les menus déroulants
  objectifs = ['prise de masse', 'perte de poids', 'maintien'];
  niveaux = ['débutant', 'intermédiaire', 'avancé'];

  constructor(
    private fb: FormBuilder,
    private userService: UserService
  ) {
    this.profileForm = this.fb.group({
      name: ['', Validators.required],
      email: [{ value: '', disabled: true }, Validators.required], // Email non modifiable
      objectif: [null],
      niveau: [null],
      poids: [null],
      taille: [null]
    });
  }

  ngOnInit(): void {
    // Étape 1 : Récupérer le profil
    this.userService.getMyProfile().subscribe({
      next: (data) => {
        this.user = data;
        // Étape 2 : Remplir le formulaire avec les données
        this.profileForm.patchValue(data);
        this.isLoading = false;
      },
      error: (err) => {
        console.error(err);
        this.isLoading = false;
      }
    });
  }

  onSubmit() {
    if (this.profileForm.invalid) {
      return;
    }
    
    this.successMessage = null;
    
    // Étape 3 : Envoyer les modifications
    this.userService.updateMyProfile(this.profileForm.value).subscribe({
      next: (updatedUser) => {
        this.user = updatedUser;
        this.profileForm.patchValue(updatedUser);
        this.successMessage = 'Profil mis à jour avec succès !';
      },
      error: (err) => {
        console.error(err);
        this.successMessage = 'Erreur lors de la mise à jour.';
      }
    });
  }
}