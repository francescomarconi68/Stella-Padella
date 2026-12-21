package it.unicam.cs.mpgc.rpg138643.model;

import it.unicam.cs.mpgc.rpg138643.utils.Nomi;

import java.util.*;

public class Dispensa {
    private final Map<String, Ingrediente> ingredienti;

    public Dispensa(Collection<Ingrediente> ingredientiIniziali) {
        Map<String, Ingrediente> mappa = new HashMap<>();

        if (ingredientiIniziali == null || ingredientiIniziali.isEmpty()) {
            throw new IllegalArgumentException("La Collezione di ingredienti non può essere null o vuota");
        }

        for (Ingrediente ing : ingredientiIniziali) {
            if (ing == null) {
                throw new IllegalArgumentException("La Collezione contiene un ingrediente uguale a null");
            }
            String chiave = ing.getNome();

            if (mappa.put(chiave, ing) != null) {
                throw new IllegalArgumentException("Ingrediente duplicato in dispensa: " + chiave);
            }
        }

        this.ingredienti = Map.copyOf(mappa);
    }

    public Optional<Ingrediente> cerca(String nome) {
        return Optional.ofNullable(nome)
                    .map(Nomi::normalizza)
                    .map(ingredienti::get);
    }

    public Collection<Ingrediente> elenco() {
        return ingredienti.values();
    }
}
