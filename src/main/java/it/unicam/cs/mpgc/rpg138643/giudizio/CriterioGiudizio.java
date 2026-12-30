package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Piatto;

public interface CriterioGiudizio {
    int PUNTEGGIO_MIN = 0;
    int PUNTEGGIO_MAX = 10;

    /**
     * Il valore che ritorna deve essere un intero da 0 a 10
     */
   int valuta(Piatto piatto);
}
