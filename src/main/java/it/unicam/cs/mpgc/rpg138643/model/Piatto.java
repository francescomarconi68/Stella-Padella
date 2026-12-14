package it.unicam.cs.mpgc.rpg138643.model;

import java.util.*;

public class Piatto {
    private Ricetta ricetta;
    private final Set<Ingrediente> ingredienti;
    private final String nome;
    private final Porzione porzione;

    public Piatto(Ricetta ricetta, Set<Ingrediente> ingredienti, Porzione porzione) {

        Set<Ingrediente> copia = Set.copyOf(ingredienti);
        if (copia.isEmpty()) {
            throw new IllegalArgumentException("Il Set di ingredienti non può essere vuoto");
        }

        if (ricetta == null) {
            throw new IllegalArgumentException("Nome non valido");
        }

        if (porzione == null){
            throw new IllegalArgumentException("La porzione non può essere null");
        }

        this.ingredienti = copia;
        this.ricetta = ricetta;
        this.porzione = porzione;
    }

    public String getNome() { return this.ricetta.getNome().strip().toLowerCase(); }

    public Set<Ingrediente> getIngredienti() {
        return ingredienti; //e' gia immutabile
    }

    public Porzione getPorzione() { return porzione; }
}
