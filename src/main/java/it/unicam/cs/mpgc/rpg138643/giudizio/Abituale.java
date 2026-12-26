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
    private final Map<String, Double> storicoVoti;

    public Abituale() {
        this(Map.of());
    }

    public Abituale (Map<String, Double> storicoIniziale) {
        super(PESI);

        if (storicoIniziale == null) {
            throw new IllegalArgumentException("Lo storico iniziale non può essere null");
        }

        boolean votiValidi = storicoIniziale.entrySet().stream()
                .allMatch(e -> e.getKey() != null && !e.getKey().isBlank()
                        && e.getValue() != null && e.getValue() >= CriterioGiudizio.PUNTEGGIO_MIN && e.getValue() <= CriterioGiudizio.PUNTEGGIO_MAX);
        if (!votiValidi) {
            throw new IllegalArgumentException("Lo storico iniziale contiene voti non validi");
        }

        this.storicoVoti = new HashMap<>(storicoIniziale);

    }

    public Map<String, Double> getStoricoVoti(){
        return Map.copyOf(storicoVoti);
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
