package fr.flashcards;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    public record NewCard(String italian, String french) {}
    public record Review(boolean correct) {}

    private final CardRepository repository;

    public CardController(CardRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Card> all() {
        return repository.findAll();
    }

    /** Cartes à réviser aujourd'hui, les plus difficiles (boîte basse) d'abord. */
    @GetMapping("/due")
    public List<Card> due() {
        return repository.findByNextReviewLessThanEqualOrderByBoxAsc(LocalDate.now());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Card create(@RequestBody NewCard body) {
        if (body.italian() == null || body.italian().isBlank()
                || body.french() == null || body.french().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "italian et french sont obligatoires");
        }
        return repository.save(new Card(body.italian().trim(), body.french().trim()));
    }

    @PostMapping("/{id}/review")
    public Card review(@PathVariable Long id, @RequestBody Review body) {
        Card card = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        card.review(body.correct());
        return repository.save(card);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
