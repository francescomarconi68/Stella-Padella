package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Piatto;

public interface CriterioGiudizio {
    /**
     * Il valore che rtorna deve essere un intero da 0 a 10
     **/

    // attributi nell'interfaccia sono sempre static final by default
    int PUNTEGGIO_MIN = 0;
    int PUNTEGGIO_MAX = 10;

   int valuta(Piatto piatto);
}
