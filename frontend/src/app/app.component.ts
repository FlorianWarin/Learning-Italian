import { Component, OnInit, computed, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Card, CardService } from './card.service';

@Component({
  selector: 'app-root',
  imports: [FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  private service = inject(CardService);

  tab = signal<'review' | 'cards'>('review');
  queue = signal<Card[]>([]);
  allCards = signal<Card[]>([]);
  revealed = signal(false);
  reviewedToday = signal(0);
  current = computed(() => this.queue()[0]);

  newItalian = '';
  newFrench = '';

  ngOnInit() {
    this.loadDue();
  }

  loadDue() {
    this.service.due().subscribe(cards => this.queue.set(cards));
  }

  loadAll() {
    this.service.all().subscribe(cards => this.allCards.set(cards));
  }

  show(tab: 'review' | 'cards') {
    this.tab.set(tab);
    tab === 'review' ? this.loadDue() : this.loadAll();
  }

  answer(correct: boolean) {
    const card = this.current();
    if (!card) return;
    this.service.review(card.id, correct).subscribe(updated => {
      this.reviewedToday.update(n => n + 1);
      this.revealed.set(false);
      // Une carte ratée revient en fin de file pour la retravailler tout de suite
      this.queue.update(([, ...rest]) => correct ? rest : [...rest, updated]);
    });
  }

  add() {
    if (!this.newItalian.trim() || !this.newFrench.trim()) return;
    this.service.create(this.newItalian, this.newFrench).subscribe(() => {
      this.newItalian = '';
      this.newFrench = '';
      this.loadAll();
    });
  }

  remove(card: Card) {
    this.service.delete(card.id).subscribe(() => this.loadAll());
  }
}
