import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { AdminService } from '../../services/admin.service';
import { User } from '../../models/user.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-admin-users',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule
  ],
  templateUrl: './admin-users.component.html'
})
export class AdminUsersComponent implements OnInit {

  users: User[] = [];
  isLoading = true;
  userForm: FormGroup;
  isEditing = false;
  currentUserId: number | null = null;

  roles = ['USER', 'ADMIN'];
  objectifs = ['prise de masse', 'perte de poids', 'maintien'];
  niveaux = ['débutant', 'intermédiaire', 'avancé'];

  constructor(
    private adminService: AdminService,
    private fb: FormBuilder
  ) {
    this.userForm = this.fb.group({
      name: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      password: [''],
      role: ['USER', Validators.required],
      objectif: [null],
      niveau: [null],
      poids: [null],   
      taille: [null]   
    });
  }

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.isLoading = true;
    this.adminService.getAllUsers().subscribe(data => {
      this.users = data;
      this.isLoading = false;
    });
  }

  onSubmit(): void {
    if (this.userForm.invalid) return;

    const formData = this.userForm.value;
    if (formData.password === '') {
      formData.password = null;
    }

    if (this.isEditing && this.currentUserId) {
      //console.log("2. Données envoyées au backend pour mise à jour :", formData);
      
      // --- Mode UPDATE ---
      this.adminService.updateUser(this.currentUserId, formData).subscribe(() => {
        this.resetForm();
        this.loadUsers();
      });
    } else {
      // --- Mode CREATE ---
      if (!formData.password) {
         this.userForm.get('password')?.setErrors({'required': true});
         return;
      }
      this.adminService.createUser(formData).subscribe(() => {
        this.resetForm();
        this.loadUsers();
      });
    }
  }

  editUser(user: User): void {
    //console.log("1. Données reçues pour la modification :", user);
    this.isEditing = true;
    this.currentUserId = user.id;
    
    // patchValue remplit le formulaire avec les données de l'utilisateur
    this.userForm.patchValue({
      name: user.name,
      email: user.email,
      role: user.role,
      objectif: user.objectif,
      niveau: user.niveau,
      poids: user.poids,     // <-- CORRIGÉ
      taille: user.taille    // <-- CORRIGÉ
    });

    // Rendre le mot de passe optionnel pour la modification
    this.userForm.get('password')?.clearValidators();
    this.userForm.get('password')?.updateValueAndValidity();
  }

  deleteUser(id: number): void {
    if (confirm('Êtes-vous sûr de vouloir supprimer cet utilisateur ?')) {
      this.adminService.deleteUser(id).subscribe(() => {
        this.loadUsers();
      });
    }
  }

  resetForm(): void {
    this.isEditing = false;
    this.currentUserId = null;
    this.userForm.reset({ 
      role: 'USER', 
      objectif: null, 
      niveau: null,
      poids: null,
      taille: null
    });
    
    this.userForm.get('password')?.setValidators([Validators.required]);
    this.userForm.get('password')?.updateValueAndValidity();
  }
}