package it.unicam.cs.mpgc.rpg138643.model;

import it.unicam.cs.mpgc.rpg138643.giudizio.Esito;

import java.util.Objects;

public class Carriera {
    public static final int STELLE_VITTORIA = 3;

    public void applica(Chef chef, Esito esito) {
        Objects.requireNonNull(chef, "Lo chef non può essere null");
        Objects.requireNonNull(esito, "L'esito non può essere null");

        switch (esito) {
            case SUPER -> premia(chef);
            case MEDIO -> { }
            case SCARSO -> penalizza(chef);
        }
    }

    private void premia(Chef chef) {
        if (chef.getGrado().isPiuAlto()) {
            chef.aggiungiStella();
        } else {
            chef.promuovi();
        }
    }

    private void penalizza(Chef chef) {
        if (chef.getGrado().isPiuAlto()) {
            if (chef.getStelle() > 0) {
                chef.perdiStella();
            } else {
                chef.retrocedi();
            }
        } else if (chef.getGrado().isPiuBasso()) {
            chef.licenzia();
        } else {
            chef.retrocedi();
        }
    }

    public boolean haVinto(Chef chef) {
        Objects.requireNonNull(chef, "Lo chef non può essere null");
        return chef.isInServizio() && chef.getStelle() >= STELLE_VITTORIA;
    }
}
