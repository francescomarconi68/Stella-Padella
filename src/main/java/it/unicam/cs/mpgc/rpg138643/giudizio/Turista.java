package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Porzione;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;

import java.util.Map;

public class Turista extends Cliente {

    private static final Map<CriterioGiudizio, Double> PESI = Map.of(
            new Correttezza(), 1.0,
            new Qualita(), 2.0,
            new Abbondanza(Porzione.ABBONDANTE), 3.0,
            new TempoAttesa(), 3.0
    );

    public Turista() {
        super(PESI);
    }

    @Override
    public String descrizione() {
        return "Turista";
    }
}
