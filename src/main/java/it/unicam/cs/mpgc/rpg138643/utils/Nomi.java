package it.unicam.cs.mpgc.rpg138643.utils;

public final class Nomi {
    private Nomi() { }   // nessuno può creare oggetti Nomi

    public static String normalizza(String testo) {
        return testo.strip().toLowerCase();
    }
}