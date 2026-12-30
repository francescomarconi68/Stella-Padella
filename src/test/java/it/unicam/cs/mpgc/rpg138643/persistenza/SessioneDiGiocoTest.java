package it.unicam.cs.mpgc.rpg138643.persistenza;

import it.unicam.cs.mpgc.rpg138643.logica.Ordine;
import it.unicam.cs.mpgc.rpg138643.logica.Partita;
import it.unicam.cs.mpgc.rpg138643.logica.Serata;
import it.unicam.cs.mpgc.rpg138643.model.Porzione;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class SessioneDiGiocoTest {

    private static class RepositoryInMemoria implements RepositoryPartita {
        private DatiSalvataggio dati;

        @Override
        public void salva(DatiSalvataggio dati) {
            this.dati = dati;
        }

        @Override
        public Optional<DatiSalvataggio> carica() {
            return Optional.ofNullable(dati);
        }

        @Override
        public void elimina() {
            this.dati = null;
        }
    }

    @Test
    void salvaDopoSerataInCorsoEdEliminaAPartitaFinita() {
        RepositoryInMemoria repo = new RepositoryInMemoria();
        SessioneDiGioco sessione = new SessioneDiGioco(repo);
        Partita partita = sessione.nuovaPartita("Marco");

        // Prima serata: partita ancora in corso -> deve salvare
        giocaSerataPerfetta(partita);
        sessione.concludiSerata();
        assertTrue(repo.carica().isPresent());

        // Completa le serate rimanenti fino a fine partita -> deve eliminare il salvataggio
        while (!partita.isFinita()) {
            giocaSerataPerfetta(partita);
            sessione.concludiSerata();
        }
        assertTrue(repo.carica().isEmpty());
    }

    private void giocaSerataPerfetta(Partita partita) {
        Serata serata = partita.nuovaSerata();
        while (!serata.isFinita()) {
            Ordine ordine = serata.ordineCorrente();
            serata.servi(ordine.ricetta().getIngredientiObbligatori(), Porzione.ABBONDANTE);
        }
    }
}
