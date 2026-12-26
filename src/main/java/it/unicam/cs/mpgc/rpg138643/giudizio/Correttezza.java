package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Ingrediente;
import it.unicam.cs.mpgc.rpg138643.model.Piatto;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;

import java.util.Collection;
import java.util.Set;

public class Correttezza implements CriterioGiudizio {

    @Override
    public int valuta(Piatto piatto) {

        //con un solo ingrediente su 5, il punteggio base scende a 10 × (1 / 5) = 2 invece di 6
        Collection<Ingrediente> presenti = piatto.getIngredienti();
        Set<Ingrediente> nonPrevisti = piatto.getRicetta().ingredientiNonPrevisti(presenti);

        double base = PUNTEGGIO_MAX * piatto.quotaIngredientiCorretti();
        int punteggio = (int) Math.round(base) - nonPrevisti.size();

        return Math.max(PUNTEGGIO_MIN, punteggio);
    }
}