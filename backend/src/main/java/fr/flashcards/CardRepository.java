package fr.flashcards;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findByNextReviewLessThanEqualOrderByBoxAsc(LocalDate date);
}
