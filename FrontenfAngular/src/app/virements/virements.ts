import {ChangeDetectorRef, Component} from '@angular/core';
import {Virementservice} from '../services/virementservice';
import {DatePipe} from '@angular/common';

@Component({
  selector: 'app-virements',
  imports: [
    DatePipe
  ],
  templateUrl: './virements.html',
  styleUrl: './virements.css',
})
export class Virements {

  virements: any[] = [];
  errorMessage: string = '';

  constructor(private virementservice: Virementservice, private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.virementservice.getVirements().subscribe({

      next: (data) => {
        console.log('Données reçues :', data);


        this.virements = data;
        this.errorMessage = '';
        this.cdr.detectChanges();
        console.log()
      },

      error: (err) => {
        console.error('Erreur :', err);
        this.errorMessage = 'Erreur lors de la récupération des virements.';
        this.cdr.detectChanges();
      }
    });
  }
}
