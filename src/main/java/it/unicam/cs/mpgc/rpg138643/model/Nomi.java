package it.unicam.cs.mpgc.rpg138643.model;

public final class Nomi {
    private Nomi() { }   // nessuno può creare oggetti Nomi

    public static String normalizza(String testo) {
        return testo.strip().toLowerCase();
    }
}