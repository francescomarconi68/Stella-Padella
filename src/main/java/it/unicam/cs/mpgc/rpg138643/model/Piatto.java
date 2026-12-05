package it.unicam.cs.mpgc.rpg138643.model;

import java.util.*;

public class Piatto {
    private final Set<Ingrediente> ingredienti;
    private final String nome;

    public Piatto(String nome, Set<Ingrediente> ingredienti) {

        Set<Ingrediente> copia = Set.copyOf(ingredienti);
        if (copia.isEmpty()) {
            throw new IllegalArgumentException("Il Set di ingredienti non può essere vuoto");
        }

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome non valido");
        }

        this.ingredienti = copia;
        this.nome = nome.strip().toLowerCase();
    }

    public String getNome() { return nome; }

    public Set<Ingrediente> getIngredienti() {
        return ingredienti; //e' gia immutabile
    }
}
