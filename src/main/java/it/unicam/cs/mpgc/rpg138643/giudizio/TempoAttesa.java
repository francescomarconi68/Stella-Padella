package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Piatto;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;

public class TempoAttesa implements CriterioGiudizio {

    @Override
    public int valuta(Piatto piatto) {
        int tempoPrevisto = piatto.getRicetta().getTempoPrevisto();
        int tempoImpiegato = piatto.getTempoImpiegato();

        if (tempoImpiegato <= tempoPrevisto) {
            return PUNTEGGIO_MAX;
        }

        int punteggio = PUNTEGGIO_MAX - (tempoImpiegato - tempoPrevisto);

        return Math.max(PUNTEGGIO_MIN, punteggio);
    }
}