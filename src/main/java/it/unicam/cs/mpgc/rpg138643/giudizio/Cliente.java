package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Piatto;

import java.util.Map;

public abstract class Cliente {
    private final Map<CriterioGiudizio, Double> pesi;
    private final double sommaPesi;
    public abstract String descrizione();

    protected Cliente(Map<CriterioGiudizio, Double> pesi) {
        // controllo: null o vuota
        if (pesi == null || pesi.isEmpty()) {
            throw new IllegalArgumentException("La mappa non può essere vuota");
        }
        // controllo: ogni peso > 0
        boolean pesiPositivi = pesi.values()
                .stream()
                .allMatch(valore -> valore > 0);
        if (!pesiPositivi) {
            throw new IllegalArgumentException("Tutti i valori della mappa devono essere maggiori di 0");
        }
        // this.pesi = copia immutabile
        this.pesi = Map.copyOf(pesi);
        // this.sommaPesi = somma dei pesi calcolata con lo stream
        this.sommaPesi = this.pesi.values()
                .stream()
                .mapToDouble(Double::doubleValue)
                .sum();
    }

    //final perche nessuna sottoclasse puo rompere l'algoritmo principale
    public final double giudica(Piatto piatto) {

        double numeratore = pesi.entrySet()
                .stream()
                .mapToDouble(coppia -> coppia.getKey().valuta(piatto) * coppia.getValue())
                .sum();

        // i pesi non cambiano quindi la loro somma si calcola solo una volta, il giudizio invece cambia ad ogni piatto
        double votoBase = numeratore / sommaPesi;

        return correggi(piatto, votoBase);
    }

    protected double correggi(Piatto piatto, double votoBase) {
        return votoBase;
    }
}