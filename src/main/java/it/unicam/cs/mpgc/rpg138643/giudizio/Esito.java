package it.unicam.cs.mpgc.rpg138643.giudizio;

import java.util.Arrays;

public enum Esito {

    SUPER(8),
    MEDIO(5),
    SCARSO(0);

    private final double sogliaMinima;

   Esito(double sogliaMinima) {
        this.sogliaMinima = sogliaMinima;
    }

    public static Esito daVoto(double voto) {

        if (voto < 0.0 || voto > 10.0 || Double.isNaN(voto)) {
            throw new IllegalArgumentException("Il voto deve essere tra 0 e 10");
        }
        return Arrays.stream(values())
                         .filter(es -> voto >= es.sogliaMinima)
                         .findFirst()
                         .orElseThrow();
    }
}
