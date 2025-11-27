// Dans : src/app/pages/admin-dashboard/admin-dashboard.component.ts
import { Component, OnInit } from '@angular/core'; // 1. Importer OnInit
import { RouterLink } from '@angular/router';
import { AdminService } from '../../services/admin.service'; // 2. Importer le service
import { CommonModule } from '@angular/common'; // 3. Importer CommonModule

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [
    RouterLink,
    CommonModule // 4. Ajouter CommonModule
  ],
  templateUrl: './admin-dashboard.component.html'
})
export class AdminDashboardComponent implements OnInit { // 5. Implémenter OnInit
  
  stats: any = null; // Pour stocker les statistiques
  isLoading = true;

  // 6. Injecter le service
  constructor(private adminService: AdminService) {}

  // 7. Charger les stats au démarrage
  ngOnInit(): void {
    this.adminService.getStats().subscribe({
      next: (data) => {
        this.stats = data;
        this.isLoading = false;
      },
      error: (err) => {
        console.error(err);
        this.isLoading = false;
      }
    });
  }
}