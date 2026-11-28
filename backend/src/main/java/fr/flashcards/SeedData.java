package fr.flashcards;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Map;

/** Ajoute quelques cartes de départ si la base est vide. */
@Component
public class SeedData implements CommandLineRunner {

    private final CardRepository repository;

    public SeedData(CardRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return;
        Map.ofEntries(
                Map.entry("ciao", "salut"),
                Map.entry("grazie", "merci"),
                Map.entry("per favore", "s'il te plaît"),
                Map.entry("buongiorno", "bonjour"),
                Map.entry("la casa", "la maison"),
                Map.entry("il gatto", "le chat"),
                Map.entry("mangiare", "manger"),
                Map.entry("bere", "boire"),
                Map.entry("oggi", "aujourd'hui"),
                Map.entry("domani", "demain")
        ).forEach((it, fr) -> repository.save(new Card(it, fr)));
    }
}
