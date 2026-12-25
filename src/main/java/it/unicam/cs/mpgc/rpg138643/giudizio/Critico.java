package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Porzione;

import java.util.Map;

public class Critico extends Cliente {

    private static final Map<CriterioGiudizio, Double> PESI = Map.of(
            new Correttezza(), 3.0,
            new Qualita(), 3.0,
            new Abbondanza(Porzione.PICCOLA), 1.0,
            new TempoAttesa(), 1.0
    );

    public Critico () {
        super(PESI);
    }

    @Override
    public String descrizione() {
        return "Cliente Gastronomico";
    }
}
