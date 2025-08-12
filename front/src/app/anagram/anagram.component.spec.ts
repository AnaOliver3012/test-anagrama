import { ComponentFixture, TestBed } from '@angular/core/testing';
import { FormsModule } from '@angular/forms';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { AnagramComponent } from './anagram.component';
import { AnagramService } from '../anagram.service';
import { of, throwError } from 'rxjs';

describe('AnagramComponent', () => {
  let component: AnagramComponent;
  let fixture: ComponentFixture<AnagramComponent>;
  let service: AnagramService;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [AnagramComponent],
      imports: [FormsModule, HttpClientTestingModule],
      providers: [AnagramService]
    }).compileComponents();
    fixture = TestBed.createComponent(AnagramComponent);
    component = fixture.componentInstance;
    service = TestBed.inject(AnagramService);
  });

  it('deve exibir erro se o input for vazio ou inválido', () => {
    component.input = '';
    component.onSubmit();
    expect(component.error).toBe('Digite apenas letras (sem espaços ou números).');
    component.input = '123';
    component.onSubmit();
    expect(component.error).toBe('Digite apenas letras (sem espaços ou números).');
  });

  it('deve buscar e exibir anagramas para input válido', () => {
    const mockAnagrams = ['abc', 'acb', 'bac'];
    spyOn(service, 'getAnagrams').and.returnValue(of(mockAnagrams));
    component.input = 'abc';
    component.onSubmit();
    expect(component.anagrams).toEqual(mockAnagrams);
    expect(component.loading).toBeFalse();
    expect(component.error).toBe('');
  });

  it('deve exibir erro se o serviço retornar erro', () => {
    spyOn(service, 'getAnagrams').and.returnValue(throwError(() => ({ status: 500 })));
    component.input = 'abc';
    component.onSubmit();
    expect(component.error).toBe('Erro ao buscar anagramas.');
    expect(component.loading).toBeFalse();
  });
});
