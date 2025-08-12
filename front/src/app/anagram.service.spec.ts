import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';
import { AnagramService } from './anagram.service';

// Teste unitário para o serviço de anagramas

describe('AnagramService', () => {
  let service: AnagramService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
      providers: [AnagramService]
    });
    service = TestBed.inject(AnagramService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('deve retornar anagramas para uma entrada válida', () => {
    const input = 'abc';
    const mockResponse = ['abc', 'acb', 'bac', 'bca', 'cab', 'cba'];

    service.getAnagrams(input).subscribe(anagrams => {
      expect(anagrams).toEqual(mockResponse);
    });

    const req = httpMock.expectOne(r => r.url.includes('/api/v1/anagrams'));
    expect(req.request.method).toBe('GET');
    expect(req.request.params.get('input')).toBe(input);
    req.flush(mockResponse);
  });

  it('deve tratar erro do backend', () => {
    const input = 'abc';
    service.getAnagrams(input).subscribe({
      next: () => fail('Deveria falhar'),
      error: (err) => {
        expect(err.status).toBe(500);
      }
    });
    const req = httpMock.expectOne(r => r.url.includes('/api/v1/anagrams'));
    req.flush('Erro', { status: 500, statusText: 'Server Error' });
  });
});
