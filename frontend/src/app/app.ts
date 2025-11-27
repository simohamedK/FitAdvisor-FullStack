// src/app/app.ts

import { Component } from '@angular/core';

// 1. Importer les modules nécessaires
import { RouterOutlet } from '@angular/router';

// 2. VÉRIFIEZ CE CHEMIN ! 
// Il doit pointer vers votre navbar.component.ts
import { NavbarComponent } from './components/navbar.component/navbar.component'; 

@Component({
  selector: 'app-root',

  // 3. Dire à Angular que ce composant est indépendant
  standalone: true, 

  // 4. Dire à Angular quels autres composants/modules sont utilisés dans le HTML
  imports: [
    RouterOutlet,
    NavbarComponent 
  ],
  
  // 5. Lier vos fichiers HTML et CSS
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class AppComponent {
  title = 'fitadvisor-frontend';
  // Le nom de la classe est probablement déjà 'AppComponent', gardez-le.
}