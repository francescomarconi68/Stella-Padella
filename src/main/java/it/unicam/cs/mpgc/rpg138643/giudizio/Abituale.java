package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Porzione;

import java.util.Map;

public class Abituale extends Cliente {
    private static final Map<CriterioGiudizio, Double> PESI = Map.of(
            new Correttezza(), 3.0,
            new Qualita(), 2.0,
            new Abbondanza(Porzione.MEDIA), 2.0,
            new TempoAttesa(), 2.0
    );

    public Abituale () {
        super(PESI);
    }
}
