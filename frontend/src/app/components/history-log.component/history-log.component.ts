// src/app/components/history-log.component/history-log.component.ts

import { Component, OnInit } from '@angular/core';
import { HistoryService } from '../../services/history.service';
import { CommonModule } from '@angular/common';

// 1. Importer les modules de formulaire
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-history-log',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule // 2. Ajouter le module de formulaires (corrige l'erreur [formGroup])
  ],
  templateUrl: './history-log.component.html',
  styleUrls: ['./history-log.component.css'] // N'oubliez pas le CSS pour la timeline
})
export class HistoryLogComponent implements OnInit {
  history: any[] = [];
  isLoading = true;
  
  // 🔥 3. TOUTES CES PROPRIÉTÉS MANQUAIENT
  editForm: FormGroup; 
  editingEntryId: number | null = null; 

  constructor(
    private historyService: HistoryService,
    private fb: FormBuilder // 4. Injecter FormBuilder
  ) {
    // 5. Initialiser le formulaire
    this.editForm = this.fb.group({
      performance: ['', Validators.required],
      feedback: ['']
    });
  }

  ngOnInit(): void {
    this.loadHistory();
  }

  loadHistory(): void {
    this.isLoading = true;
    this.historyService.getMyHistory().subscribe(data => {
      this.history = data;
      this.isLoading = false;
    });
  }

  // 🔥 6. TOUTES CES MÉTHODES MANQUAIENT
  deleteEntry(id: number): void {
    if (confirm('Êtes-vous sûr de vouloir supprimer cette entrée ?')) {
      this.historyService.deleteHistoryEntry(id).subscribe(() => {
        this.loadHistory(); // Recharger la liste
      });
    }
  }

  startEdit(entry: any): void {
    this.editingEntryId = entry.historyId; 
    this.editForm.patchValue({
      performance: entry.performance,
      feedback: entry.feedback
    });
  }

  cancelEdit(): void {
    this.editingEntryId = null;
    this.editForm.reset();
  }

  saveEdit(id: number): void {
    if (this.editForm.invalid) return;

    this.historyService.updateHistoryEntry(id, this.editForm.value).subscribe(() => {
      this.cancelEdit(); 
      this.loadHistory();
    });
  }
}