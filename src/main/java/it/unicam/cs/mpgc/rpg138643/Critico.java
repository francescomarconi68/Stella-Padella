package it.unicam.cs.mpgc.rpg138643;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Critico extends Cliente {
    private static final Map<CriterioGiudizio, Double> PESI = Map.of(
            new Correttezza(), 3.0,
            new Qualita(), 3.0,
            new Abbondanza(), 1.0,
            new TempoAttesa(), 1.0
    );

    public Critico () {
        super(PESI);
    }
}
