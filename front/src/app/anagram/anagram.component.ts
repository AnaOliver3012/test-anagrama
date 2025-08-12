import { Component } from '@angular/core';
import { AnagramService } from '../anagram.service';

@Component({
  selector: 'app-anagram',
  templateUrl: './anagram.component.html',
  styleUrls: ['./anagram.component.css']
})
export class AnagramComponent {
  input = '';
  anagrams: string[] = [];
  error = '';
  loading = false;

  constructor(private anagramService: AnagramService) { }

  /**
   * Submete o formulário para buscar os anagramas
   */
  onSubmit(): void {
    this.error = '';
    this.anagrams = [];
    if (!this.input || !/^[a-zA-Z]+$/.test(this.input)) {
      this.error = 'Digite apenas letras (sem espaços ou números).';
      return;
    }
    this.loading = true;
    this.anagramService.getAnagrams(this.input)
      .subscribe({
        next: (result) => {
          this.anagrams = result;
          this.loading = false;
        },
        error: () => {
          this.error = 'Erro ao buscar anagramas.';
          this.loading = false;
        }
      });
  }
}
