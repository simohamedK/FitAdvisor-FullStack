
import { Component, OnInit } from '@angular/core';
import { ProgramService } from '../../services/program.service'; // ⚠️ Vérifiez ce chemin
import { Program } from '../../models/program.model'; // ⚠️ Vérifiez ce chemin
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-programs',
  standalone: true,
  imports: [
    CommonModule
    ],
  templateUrl: './programs.component.html',
  styleUrls: ['./programs.component.css'] // N'oubliez pas de créer ce fichier
})
export class ProgramsComponent implements OnInit {
  
  programs: Program[] = [];
  isLoading = true;

  constructor(private programService: ProgramService) {}

  ngOnInit(): void {
    // Appelle le service pour récupérer tous les programmes
    this.programService.getAllPrograms().subscribe(data => {
      this.programs = data;
      this.isLoading = false;
    });
  }

  // Fonction pour obtenir la bonne classe de badge Bootstrap
  getLevelClass(level: string): string {
    switch (level) {
      case 'débutant': return 'bg-success';
      case 'intermédiaire': return 'bg-warning';
      case 'avancé': return 'bg-danger';
      default: return 'bg-secondary';
    }
  }
}