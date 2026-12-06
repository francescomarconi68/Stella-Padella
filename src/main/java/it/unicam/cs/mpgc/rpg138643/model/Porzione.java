package it.unicam.cs.mpgc.rpg138643.model;

import java.util.Objects;

public enum Porzione {
    ABBONDANTE(3),
    MEDIA(2),
    PICCOLA(1);

    private final int livello;

    Porzione(int livello) {
        this.livello = livello;
    }

    // calcola la distanza assoluta tra la porzione e un'altra
    public int distanzaDa(Porzione altra) {
        if (altra == null){
            throw new IllegalArgumentException("La porzione di confronto non può essere null");
        }

        return Math.abs(this.livello - altra.livello);
    }
}
