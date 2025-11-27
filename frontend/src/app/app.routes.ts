// src/app/app.routes.ts

import { Routes } from '@angular/router';

import { CatalogueComponent } from './components/catalogue.component/catalogue.component';
import { LoginComponent } from './components/login.component/login.component';
import { RegisterComponent } from './components/register.component/register.component';
import { ProfileComponent } from './components/profile.component/profile.component';
import { RecommendationsComponent } from './components/recommendations.component/recommendations.component';
import { AdminExercisesComponent } from './components/admin-exercises.component/admin-exercises.component';
import { AdminDashboardComponent } from './components/admin-dashboard.component/admin-dashboard.component';
import { AdminUsersComponent } from './components/admin-users.component/admin-users.component';

// Importez vos gardes
import { AuthGuard } from './services/auth.guard';
import { AdminGuard } from './services/admin.guard';
import { HistoryLogComponent } from './components/history-log.component/history-log.component';
import { LikedExercisesComponent } from './components/liked-exercises.component/liked-exercises.component';
import { AdminProgramEditComponent } from './components/admin-program-edit.component/admin-program-edit.component';
import { AdminProgramsListComponent } from './components/admin-programs-list.component/admin-programs-list.component';
import { ProgramsComponent } from './components/programs.component/programs.component';

export const routes: Routes = [
  // Routes publiques
  { path: '', component: CatalogueComponent },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'programs', component: ProgramsComponent },

  // Routes "USER" protégées par AuthGuard (UserGuard)
  { 
    path: 'profile', 
    component: ProfileComponent, 
    canActivate: [AuthGuard] // Ne laisse passer que les "USER"
  },
  { 
    path: 'recommendations', 
    component: RecommendationsComponent, 
    canActivate: [AuthGuard] // Ne laisse passer que les "USER"
  },

  // Routes "ADMIN" protégées par AdminGuard
  { 
    path: 'admin', // Page principale du tableau de bord
    component: AdminDashboardComponent, 
    canActivate: [AdminGuard]
  },
  { 
    path: 'admin/exercises', // Gérer les exercices
    component: AdminExercisesComponent, 
    canActivate: [AdminGuard] 
  },
  { 
    path: 'admin/users', // Gérer les utilisateurs
    component: AdminUsersComponent, 
    canActivate: [AdminGuard] 
  },
  { 
    path: 'history', 
    component: HistoryLogComponent, 
    canActivate: [AuthGuard] // Seulement pour les "USER"
  },
  { 
    path: 'my-likes', 
    component: LikedExercisesComponent, 
    canActivate: [AuthGuard] // Seuls les "USER"
  },
  // ...
  { 
    path: 'admin/programs', // La liste
    component: AdminProgramsListComponent, 
    canActivate: [AdminGuard] 
  },
  { 
    path: 'admin/programs/new', // <-- NOUVELLE ROUTE pour la création
    component: AdminProgramEditComponent, 
    canActivate: [AdminGuard] 
  },
  { 
    path: 'admin/programs/edit/:id', // <-- L'ancienne route pour la modification
    component: AdminProgramEditComponent, 
    canActivate: [AdminGuard] 
  },
  // Route "Catch-all" à la fin
  { path: '**', redirectTo: '' }
];