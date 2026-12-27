package it.unicam.cs.mpgc.rpg138643.ui;

import it.unicam.cs.mpgc.rpg138643.giudizio.Esito;
import it.unicam.cs.mpgc.rpg138643.model.*;
import it.unicam.cs.mpgc.rpg138643.persistenza.ConvertitorePartita;
import it.unicam.cs.mpgc.rpg138643.persistenza.DatiSalvataggio;
import it.unicam.cs.mpgc.rpg138643.persistenza.RepositoryPartita;

import java.util.HashSet;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GiocoConsole {
    //private final Partita partita;
    private final Scanner scanner;
    private final RepositoryPartita repository;

    public GiocoConsole(Scanner scanner, RepositoryPartita repository) {

        if (scanner == null || repository == null) {
            throw new IllegalArgumentException("Scanner e repository non possono essere null");
        }
        this.scanner = scanner;
        this.repository = repository;
    }

    public void avvia() {
        Partita partita = preparaPartita();
        Chef chef = partita.getChef();


        System.out.println("=== BENVENUTO IN CUCINA, CHEF " + chef.getNome().strip().toUpperCase() + "! ===");
        System.out.println("Obiettivo: raggiungere le " + Carriera.STELLE_VITTORIA + " stelle Michelin entro " + partita.getSerateMassime() + " serate.\n");

        while (!partita.isFinita()) {
            giocaSerata(partita);
        }

        stampaEsitoFinale(partita);
    }

    private Partita preparaPartita() {
        try {
            Optional<DatiSalvataggio> salvataggio = repository.carica();
            if (salvataggio.isPresent()) {
                Partita caricata = ConvertitorePartita.ripristinaPartita(salvataggio.get());
                if (!caricata.isFinita()) {
                    System.out.printf("Trovato salvataggio: Chef %s (Grado: %s, Stelle: %d, Serata %d/%d).%n",
                            caricata.getChef().getNome(),
                            caricata.getChef().getGrado(),
                            caricata.getChef().getStelle(),
                            caricata.getNumeroSerata(),
                            caricata.getSerateMassime());
                    if (chiediConferma("Vuoi continuare la partita salvata? (S/N): ")) {
                        return caricata;
                    }
                }
            }
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("ATTENZIONE: Il salvataggio esistente è danneggiato o non valido (" + e.getMessage() + ").");
            System.out.println("Verrà avviata una nuova partita.");
        }

        return Ristorante.nuovaPartita(leggiNomeChef());
    }

    private void giocaSerata(Partita partita) {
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

            Set<Ingrediente> scelti = leggiIngredienti(partita);
            Porzione porzione = leggiPorzione();

            double voto = serata.servi(scelti, porzione);
            System.out.printf("Giudizio di %s: %.1f su 10%n", ordine.cliente().descrizione(), voto);
        }

        // salvo grado e stelle per mostrare cosa è cambiato
        Grado gradoPrima = chef.getGrado();
        int stellePrima = chef.getStelle();

        Esito esito = partita.concludiSerata();

        if (partita.isFinita()) {
            repository.elimina();
        } else {
            repository.salva(ConvertitorePartita.esporta(partita));
            System.out.println("[Partita salvata automaticamente]");
        }

        stampaResocontoSerata(partita, esito, gradoPrima, stellePrima);
    }

    private void stampaResocontoSerata(Partita partita, Esito esito, Grado gradoPrima, int stellePrima) {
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

    private Set<Ingrediente> leggiIngredienti(Partita partita) {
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
            boolean erroreTrovato = false;

            for (String p : parti) {
                String pulito = p.strip();
                if (pulito.isEmpty()) {
                    continue;
                }
                Optional<Ingrediente> ing = dispensa.cerca(pulito);
                if (ing.isPresent()) {
                    scelti.add(ing.get());
                } else {
                    System.out.println("Ingrediente '" + pulito + "' non trovato in dispensa. Riprova.");
                    erroreTrovato = true;
                    break;
                }
            }

            if (!erroreTrovato && !scelti.isEmpty()) {
                return scelti;
            }
            if (!erroreTrovato) {
                System.out.println("Devi scegliere almeno un ingrediente valido.");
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

    private boolean chiediConferma(String domanda){
        while (true) {
            System.out.print(domanda);
            String risposta = scanner.nextLine().strip().toUpperCase();
            if (risposta.equals("S")) {
                return true;
            }
            if (risposta.equals("N")) {
                return false;
            }
            System.out.println("Risposta non valida. Inserisci S oppure N.");
        }
    }

    private String leggiNomeChef() {
        while (true) {
            System.out.print("Inserisci il nome dello Chef: ");
            String nome = scanner.nextLine().strip();
            if (!nome.isEmpty()) {
                return nome;
            }
            System.out.println("Il nome non può essere vuoto.");
        }
    }

    private void stampaEsitoFinale(Partita partita) {
        System.out.println("\n==================================================");
        if (partita.haVinto()) {
            System.out.println("HAI VINTO! Adesso hai 3 stelle Michelin.");
        } else if (!partita.getChef().isInServizio()) {
            System.out.println("E' FINITA: Sei stato licenziato!");
        } else {
            System.out.println("TEMPO SCADUTO: Serate terminate senza raggiungere le " + Carriera.STELLE_VITTORIA + " stelle.");
        }
        System.out.println("==================================================");
    }
}
