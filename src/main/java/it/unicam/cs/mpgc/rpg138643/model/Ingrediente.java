package it.unicam.cs.mpgc.rpg138643.model;

import it.unicam.cs.mpgc.rpg138643.utils.Nomi;

import java.util.Objects;

public final class Ingrediente {
    private final String nome;
    private final int qualita;
    private static final int QUALITA_MIN = 1; // valori che possono essere da 1 a 10
    private static final int QUALITA_MAX = 10;

    public Ingrediente(String nome, int qualita) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome non valido");
        }
        this.nome = Nomi.normalizza(nome);

        //controllo qualita fuori scala
        if (qualita < QUALITA_MIN || qualita > QUALITA_MAX) {
            throw new IllegalArgumentException("La qualita ingrediente è compresa tra 1 a 10");
        }
        this.qualita = qualita;
    }

    @Override
    public int hashCode () {
        return Objects.hash(nome); //nome identifica l'ingrediente e ci permette di capire che l’oggetto e’ unico
    }

    @Override
    public boolean equals (Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Ingrediente other)) return false;

        //if (!(obj instanceof Ingrediente)) return false;
        //Ingrediente other = (Ingrediente) obj;

        return this.nome.equals(other.nome);
    }

    public String getNome() { return nome; }
    public int getQualita() { return qualita; }
}