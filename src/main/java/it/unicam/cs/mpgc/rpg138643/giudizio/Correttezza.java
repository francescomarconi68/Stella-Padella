package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Ingrediente;
import it.unicam.cs.mpgc.rpg138643.model.Piatto;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;

import java.util.Collection;
import java.util.Set;

public class Correttezza implements CriterioGiudizio {

    @Override
    public int valuta(Piatto piatto) {
        Collection<Ingrediente> presenti = piatto.getIngredienti();

        Set<Ingrediente> mancanti = piatto.getRicetta().ingredientiMancanti(presenti);
        Set<Ingrediente> nonPrevisti = piatto.getRicetta().ingredientiNonPrevisti(presenti);

        int punteggio = PUNTEGGIO_MAX - mancanti.size() - nonPrevisti.size();

        return Math.max(PUNTEGGIO_MIN, punteggio);
    }
}