package it.unicam.cs.mpgc.rpg138643.model;

import it.unicam.cs.mpgc.rpg138643.utils.Nomi;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class Ricetta {
    private final String nome;
    private final Set<Ingrediente> ingredientiObbligatori;
    private final int tempoPrevisto;

    public Ricetta(String nome, Set<Ingrediente> ingredientiObbligatori, int tempoPrevisto) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome ricetta non valido");
        }

        Set<Ingrediente> copia = Set.copyOf(ingredientiObbligatori);
        if (copia.isEmpty()) {
            throw new IllegalArgumentException("La ricetta deve avere degli ingredienti");
        }

        if (tempoPrevisto <= 0) {
            throw new IllegalArgumentException("Il tempo previsto della ricetta deve essere maggiore di 0");
        }

        this.nome = Nomi.normalizza(nome);
        this.ingredientiObbligatori = copia;
        this.tempoPrevisto = tempoPrevisto;
    }

    public String getNome() {
        return nome;
    }

    public Set<Ingrediente> getIngredientiObbligatori() {
        return ingredientiObbligatori;
    }

    public int getTempoPrevisto() {
        return tempoPrevisto;
    }

    // Ingredienti della ricetta che mancano nel piatto
    public Set<Ingrediente> ingredientiMancanti(Collection<Ingrediente> ingredientiPresenti) {
        Set<Ingrediente> mancanti = new HashSet<>(this.ingredientiObbligatori);
        mancanti.removeAll(ingredientiPresenti);
        return Set.copyOf(mancanti);
    }

    // Ingredienti usati che la ricetta non prevede
    public Set<Ingrediente> ingredientiNonPrevisti(Collection<Ingrediente> ingredientiUsati) {
        Set<Ingrediente> nonPrevisti = new HashSet<>(ingredientiUsati);
        nonPrevisti.removeAll(this.ingredientiObbligatori);
        return Set.copyOf(nonPrevisti);
    }
}