package it.unicam.cs.mpgc.rpg138643.model;

import java.util.*;

public class Piatto {
    private final Set<Ingrediente> ingredienti;
    private final String nome;
    private final Porzione porzione;

    public Piatto(String nome, Set<Ingrediente> ingredienti, Porzione porzione) {

        Set<Ingrediente> copia = Set.copyOf(ingredienti);
        if (copia.isEmpty()) {
            throw new IllegalArgumentException("Il Set di ingredienti non può essere vuoto");
        }

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome non valido");
        }

        if (porzione == null){
            throw new IllegalArgumentException("La porzione non può essere null");
        }

        this.ingredienti = copia;
        this.nome = nome.strip().toLowerCase();
        this.porzione = porzione;
    }

    public String getNome() { return nome; }

    public Set<Ingrediente> getIngredienti() {
        return ingredienti; //e' gia immutabile
    }

    public Porzione getPorzione() { return porzione; }
}
