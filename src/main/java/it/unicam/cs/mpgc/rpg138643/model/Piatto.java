package it.unicam.cs.mpgc.rpg138643.model;

import java.util.*;

public class Piatto {
    private final Ricetta ricetta;
    private final Set<Ingrediente> ingredienti;
    private final Porzione porzione;
    private final int tempoImpiegato;

    public Piatto(Ricetta ricetta, Set<Ingrediente> ingredienti, Porzione porzione, int tempoImpiegato) {

        if (ricetta == null) {
            throw new IllegalArgumentException("La ricetta non può essere null");
        }

        Set<Ingrediente> copia = Set.copyOf(ingredienti);
        if (copia.isEmpty()) {
            throw new IllegalArgumentException("Il Set di ingredienti non può essere vuoto");
        }

        if (porzione == null) {
            throw new IllegalArgumentException("La porzione non può essere null");
        }

        if (tempoImpiegato < 0) {
            throw new IllegalArgumentException("Il tempo impiegato non può essere minore di 0");
        }

        this.ricetta = ricetta;
        this.ingredienti = copia;
        this.porzione = porzione;
        this.tempoImpiegato = tempoImpiegato;
    }

    public String getNome() {
        return ricetta.getNome();
    }

    public Ricetta getRicetta() {
        return ricetta;
    }

    public Set<Ingrediente> getIngredienti() {
        return ingredienti; //e' gia immutabile
    }

    public Porzione getPorzione() {
        return porzione;
    }

    public int getTempoImpiegato() {
        return tempoImpiegato;
    }

    public double quotaIngredientiCorretti() {
        Set<Ingrediente> obbligatori = ricetta.getIngredientiObbligatori();

        int mancanti = ricetta.ingredientiMancanti(ingredienti).size();
        int presentiCorretti = obbligatori.size() - mancanti;
        return (double) presentiCorretti / obbligatori.size();
    }
}
