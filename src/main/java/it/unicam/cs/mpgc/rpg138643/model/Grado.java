package it.unicam.cs.mpgc.rpg138643.model;

import java.util.Arrays;
import java.util.Optional;

public enum Grado {
    CHEF_DE_PARTIE(1),
    SOUS_CHEF(2),
    CHEF_DE_CUISINE(3),
    EXECUTIVE_CHEF(4);

    private final int livello;

    Grado(int livello) {
        this.livello = livello;
    }

    public boolean isPiuAlto() {
        return perLivello(this.livello + 1).isEmpty();
    }

    public boolean isPiuBasso() {
        return perLivello(this.livello - 1).isEmpty();
    }

    public Grado successivo() {
        return perLivello(this.livello + 1)
                .orElseThrow(() -> new IllegalStateException("Lo chef è già al grado più alto"));
    }

    public Grado precedente() {
        return perLivello(this.livello - 1)
                .orElseThrow(() -> new IllegalStateException("Lo chef è già al grado più basso"));
    }

    private static Optional<Grado> perLivello(int livello) {
        return Arrays.stream(values())
                .filter(g -> g.livello == livello)
                .findFirst();
    }

    public boolean isSopra(Grado altro) {
        if (altro == null) {
            throw new IllegalArgumentException("Il grado da confrontare non può essere null");
        }
        return this.livello > altro.livello;
    }
}
