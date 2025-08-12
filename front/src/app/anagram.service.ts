
import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AnagramService {
  private apiUrl = '/api/v1/anagrams';

  constructor(private http: HttpClient) { }

  /**
   * Busca os anagramas para a palavra/letras informadas.
   * @param input Palavra/letras para gerar anagramas
   */
  getAnagrams(input: string): Observable<string[]> {
    const params = new HttpParams().set('input', input);
    return this.http.get<string[]>(this.apiUrl, { params });
  }
}
