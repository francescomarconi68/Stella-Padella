package it.unicam.cs.mpgc.rpg138643.persistenza;

import it.unicam.cs.mpgc.rpg138643.logica.Esito;
import it.unicam.cs.mpgc.rpg138643.logica.Partita;
import it.unicam.cs.mpgc.rpg138643.logica.Ristorante;

import java.util.Optional;

public class SessioneDiGioco {
    private final RepositoryPartita repository;
    private Partita partita;

    public SessioneDiGioco(RepositoryPartita repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Il repository non può essere null");
        }
        this.repository = repository;
    }

    public Optional<Partita> caricaPartitaInCorso() {
        Optional<DatiSalvataggio> salvataggio = repository.carica();
        if (salvataggio.isEmpty()) {
            return Optional.empty();
        }
        Partita ripristinata;
        try {
            ripristinata = ConvertitorePartita.ripristinaPartita(salvataggio.get());
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Il salvataggio è danneggiato", e);
        }
        if (ripristinata.isFinita()) {
            return Optional.empty();
        }
        return Optional.of(ripristinata);
    }

    public Partita riprendi(Partita partitaSalvata) {
        if (partitaSalvata == null) {
            throw new IllegalArgumentException("La partita non può essere null");
        }
        this.partita = partitaSalvata;
        return this.partita;
    }

    public Partita nuovaPartita(String nomeChef) {
        this.partita = Ristorante.nuovaPartita(nomeChef);
        return this.partita;
    }

    public Partita getPartita() {
        if (partita == null) {
            throw new IllegalStateException("Nessuna partita attiva nella sessione");
        }
        return partita;
    }

    public Esito concludiSerata() {
        Partita attiva = getPartita();
        Esito esito = attiva.concludiSerata();
        if (attiva.isFinita()) {
            repository.elimina();
        } else {
            repository.salva(ConvertitorePartita.esporta(attiva));
        }
        return esito;
    }
}
