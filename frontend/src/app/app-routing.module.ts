// src/app/app-routing.module.ts
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

// Les pages
import { CatalogueComponent } from './components/catalogue.component/catalogue.component';
import { LoginComponent } from './components/login.component/login.component';
import { RegisterComponent } from './components/register.component/register.component';
import { ProfileComponent } from './components/profile.component/profile.component';
import { RecommendationsComponent } from './components/recommendations.component/recommendations.component';
import { AdminExercisesComponent } from './components/admin-exercises.component/admin-exercises.component';

// Le garde
import { AuthGuard } from './services/auth.guard';

const routes: Routes = [
  // Routes publiques
  { path: '', component: CatalogueComponent }, // Page d'accueil
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },

  // Routes protégées par le AuthGuard
  { 
    path: 'profile', 
    component: ProfileComponent, 
    canActivate: [AuthGuard] // Seuls les utilisateurs connectés
  },
  { 
    path: 'recommendations', 
    component: RecommendationsComponent, 
    canActivate: [AuthGuard] // Seuls les utilisateurs connectés
  },
  { 
    path: 'admin/exercises', 
    component: AdminExercisesComponent, 
    canActivate: [AuthGuard] 
    // TODO: Vous devriez créer un AdminGuard qui vérifie le RÔLE
  },

  // Rediriger vers l'accueil si la route n'existe pas
  { path: '**', redirectTo: '' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }