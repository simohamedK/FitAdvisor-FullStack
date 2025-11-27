import { Component, OnInit } from '@angular/core';
import { ProgramService } from '../../services/program.service';
import { Program } from '../../models/program.model';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-admin-programs-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './admin-programs-list.component.html'
})
export class AdminProgramsListComponent implements OnInit {
  programs: Program[] = [];
  isLoading = true;

  constructor(private programService: ProgramService, private router: Router) {}

  ngOnInit(): void {
    this.loadPrograms();
  }

  loadPrograms(): void {
    this.programService.getAllPrograms().subscribe(data => {
      this.programs = data;
      this.isLoading = false;
    },
    error => {
      console.error('Erreur lors du chargement des programmes', error);
      this.isLoading = false;
    });
  }

  createNewProgram(): void {
    this.router.navigate(['/admin/programs/new']); 
  }

  deleteProgram(id: number): void {
    if (confirm('Supprimer ce programme et tous ses exercices ?')) {
      this.programService.deleteProgram(id).subscribe(() => this.loadPrograms());
    }
  }
}