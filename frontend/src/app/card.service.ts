import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

export interface Card {
  id: number;
  italian: string;
  french: string;
  box: number;
  nextReview: string;
}

@Injectable({ providedIn: 'root' })
export class CardService {
  private http = inject(HttpClient);
  private url = '/api/cards';

  due() { return this.http.get<Card[]>(`${this.url}/due`); }
  all() { return this.http.get<Card[]>(this.url); }
  create(italian: string, french: string) { return this.http.post<Card>(this.url, { italian, french }); }
  review(id: number, correct: boolean) { return this.http.post<Card>(`${this.url}/${id}/review`, { correct }); }
  delete(id: number) { return this.http.delete<void>(`${this.url}/${id}`); }
}
