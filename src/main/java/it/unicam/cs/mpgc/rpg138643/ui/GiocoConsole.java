package it.unicam.cs.mpgc.rpg138643.ui;

import it.unicam.cs.mpgc.rpg138643.giudizio.Esito;
import it.unicam.cs.mpgc.rpg138643.model.*;

import java.util.HashSet;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GiocoConsole {
    private final Partita partita;
    private final Scanner scanner;

    public GiocoConsole(Partita partita, Scanner scanner) {
        this.partita = partita;
        this.scanner = scanner;
    }

    public void avvia() {
        Chef chef = partita.getChef();
        System.out.println("=== BENVENUTO IN CUCINA, CHEF " + chef.getNome().strip().toUpperCase() + "! ===");
        System.out.println("Obiettivo: raggiungere le 3 stelle Michelin entro " + partita.getSerateMassime() + " serate.\n");

        while (!partita.isFinita()) {
            giocaSerata();
        }

        stampaEsitoFinale();
    }

    private void giocaSerata() {
        Chef chef = partita.getChef();
        Serata serata = partita.nuovaSerata();

        System.out.printf("%n==================================================%n");
        System.out.printf("SERATA %d su %d | Grado: %s | Stelle: %d%n",
                partita.getNumeroSerata(),
                partita.getSerateMassime(),
                chef.getGrado(),
                chef.getStelle());
        System.out.printf("==================================================%n");

        while (!serata.isFinita()) {
            Ordine ordine = serata.ordineCorrente();
            System.out.println("\nCliente: " + ordine.cliente().descrizione() + " | Ordina: " + ordine.ricetta().getNome());

            Set<Ingrediente> scelti = leggiIngredienti();
            Porzione porzione = leggiPorzione();

            double voto = serata.servi(scelti, porzione);
            System.out.printf("Giudizio di %s: %.1f su 10%n", ordine.cliente().descrizione(), voto);
        }

        // salvo grado e stelle per mostrare cosa è cambiato
        Grado gradoPrima = chef.getGrado();
        int stellePrima = chef.getStelle();

        Esito esito = partita.concludiSerata();

        stampaResocontoSerata(esito, gradoPrima, stellePrima);
    }

    private void stampaResocontoSerata(Esito esito, Grado gradoPrima, int stellePrima) {
        Chef chef = partita.getChef();
        System.out.println("\n*** ESITO SERATA: " + esito + " ***");

        if (!chef.isInServizio()) {
            System.out.println("Mi dispiace, il capo ti ha sollevato dall'incarico!");
        } else if (chef.getStelle() > stellePrima) {
            System.out.println("STELLA GUADAGNATA! Ora hai " + chef.getStelle() + " stelle!");
        } else if (chef.getStelle() < stellePrima) {
            System.out.println("Stella persa... Ora hai " + chef.getStelle() + " stelle.");
        } else if (chef.getGrado().isSopra(gradoPrima)) {
            System.out.println("PROMOSSO a " + chef.getGrado() + "!");
        } else if (gradoPrima.isSopra(chef.getGrado())) {
            System.out.println("RETROCESSO a " + chef.getGrado() + ".");
        } else {
            System.out.println("Nessun cambiamento di grado (" + chef.getGrado()
                    + ", " + chef.getStelle() + " stelle).");
        }
    }

    private Set<Ingrediente> leggiIngredienti() {
        Dispensa dispensa = partita.getDispensa();
        String elencoNomi = dispensa.elenco().stream()
                .map(i -> i.getNome() + " (Q: " + i.getQualita() + ")")
                .collect(Collectors.joining(", "));
        System.out.println("Dispensa: [" + elencoNomi + "]");

        while (true) {
            System.out.print("Scrivi gli ingredienti separati da una virgola: ");
            String riga = scanner.nextLine();
            String[] parti = riga.split(",");
            Set<Ingrediente> scelti = new HashSet<>();

            for (String p : parti) {
                Optional<Ingrediente> ing = dispensa.cerca(p);
                if (ing.isPresent()) {
                    scelti.add(ing.get());
                } else if (!p.isBlank()) {
                    System.out.println("  (Attenzione: '" + p.strip() + "' non è in dispensa, ignorato)");
                }
            }
            if (scelti.isEmpty()) {
                System.out.println("Devi scegliere almeno un ingrediente valido.");
            } else {
                return scelti;
            }
        }
    }

    private Porzione leggiPorzione() {
        Porzione[] valori = Porzione.values();
        for (int i = 0; i < valori.length; i++) {
            System.out.println(" " + (i + 1) + " = " + valori[i]);
        }

        while (true) {
            System.out.print("Scegli il numero della porzione (1-" + valori.length + "): ");
            String riga = scanner.nextLine().strip();
            try {
                int scelta = Integer.parseInt(riga);
                if (scelta >= 1 && scelta <= valori.length) {
                    return valori[scelta - 1];
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Scelta non valida.");
        }
    }

    private void stampaEsitoFinale() {
        System.out.println("\n==================================================");
        if (partita.haVinto()) {
            System.out.println("HAI VINTO! Adesso hai 3 stelle Michelin.");
        } else if (!partita.getChef().isInServizio()) {
            System.out.println("E' FINITA: Sei stato licenziato!");
        } else {
            System.out.println("TEMPO SCADUTO: Serate terminate senza raggiungere le 3 stelle.");
        }
        System.out.println("==================================================");
    }
}
