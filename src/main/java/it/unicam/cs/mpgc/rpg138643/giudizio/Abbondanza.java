package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Piatto;
import it.unicam.cs.mpgc.rpg138643.model.Porzione;

public class Abbondanza implements CriterioGiudizio {
    private final Porzione porzionePreferita;

    public Abbondanza(Porzione porzionePreferita){
        if (porzionePreferita == null) {
            throw new IllegalArgumentException("parametro porzione preferita non valido");
        }
        this.porzionePreferita = porzionePreferita;
    }

    @Override
    public int valuta(Piatto piatto) {
        int distanza = piatto.getPorzione().distanzaDa(porzionePreferita);

        return switch (distanza) {
            case 0 -> 10; // porzione giusta
            case 1 -> 7;  // un livello di differenza
            default -> 3;  // due livelli di differenza
        };
    }
}