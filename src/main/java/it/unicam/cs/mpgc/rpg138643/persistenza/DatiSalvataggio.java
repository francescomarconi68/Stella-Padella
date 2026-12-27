package it.unicam.cs.mpgc.rpg138643.persistenza;

import it.unicam.cs.mpgc.rpg138643.model.Grado;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public record DatiSalvataggio(String nomeChef,
                              Grado grado,
                              int stelle,
                              boolean inServizio,
                              int numeroSerata,
                              List<Map<String, Double>> storicoAbituali) {

    public DatiSalvataggio {
        if (storicoAbituali == null) {
            throw new IllegalArgumentException("Lo storico degli abituali non può essere null");
        }
        storicoAbituali = storicoAbituali.stream()
                .map(mappa -> {
                    if (mappa == null) {
                        throw new IllegalArgumentException("La mappa dello storico non può essere null");
                    }
                    return Map.copyOf(mappa);
                })
                .toList();
    }
}
