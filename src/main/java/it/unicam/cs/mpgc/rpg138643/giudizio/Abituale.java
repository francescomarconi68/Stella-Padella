package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Piatto;
import it.unicam.cs.mpgc.rpg138643.model.Porzione;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;

import java.util.HashMap;
import java.util.Map;

public class Abituale extends Cliente {

    private static final double PENALIZZAZIONE = 1.0;
    private static final Map<CriterioGiudizio, Double> PESI = Map.of(
            new Correttezza(), 3.0,
            new Qualita(), 2.0,
            new Abbondanza(Porzione.MEDIA), 2.0,
            new TempoAttesa(), 2.0
    );
    private final Map<String, Double> storicoVoti = new HashMap<>();

    public Abituale () {
        super(PESI);
    }

    @Override
    protected double correggi(Piatto piatto, double votoBase) {
        String nome = piatto.getNome();
        Double votoPrecedente = storicoVoti.get(nome);
        storicoVoti.put(nome, votoBase);

        if (votoPrecedente == null || votoBase >= votoPrecedente) {
            return votoBase;
        } else {
            return Math.max(0, votoBase - PENALIZZAZIONE);
        }
    }

    @Override
    public String descrizione() {
        return "Cliente Abituale";
    }
}
