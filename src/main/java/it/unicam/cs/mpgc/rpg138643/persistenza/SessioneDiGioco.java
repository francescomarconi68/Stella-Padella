package it.unicam.cs.mpgc.rpg138643.persistenza;

import it.unicam.cs.mpgc.rpg138643.logica.Esito;
import it.unicam.cs.mpgc.rpg138643.logica.Partita;
import it.unicam.cs.mpgc.rpg138643.logica.Ristorante;

import java.util.Optional;

/**
 * Coordina il ciclo di vita della partita insieme alla sua persistenza,
 * evitando che le diverse interfacce utente (console, GUI) duplichino
 * le regole di caricamento, salvataggio ed eliminazione.
 */
public class SessioneDiGioco {
    private final RepositoryPartita repository;
    private Partita partita;

    public SessioneDiGioco(RepositoryPartita repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Il repository non può essere null");
        }
        this.repository = repository;
    }

    /**
     * Tenta di caricare e ricostruire una partita salvata non ancora conclusa.
     *
     * @return la partita ripristinata, oppure {@link Optional#empty()} se assente o già terminata
     * @throws IllegalStateException se il salvataggio è corrotto
     * @throws IllegalArgumentException se i dati salvati violano i vincoli del dominio
     */
    public Optional<Partita> caricaPartitaInCorso() {
        Optional<DatiSalvataggio> salvataggio = repository.carica();
        if (salvataggio.isEmpty()) {
            return Optional.empty();
        }
        Partita ripristinata = ConvertitorePartita.ripristinaPartita(salvataggio.get());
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

    /**
     * Conclude la serata corrente e aggiorna la persistenza:
     * elimina il salvataggio se la partita è terminata, altrimenti salva i progressi.
     */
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
