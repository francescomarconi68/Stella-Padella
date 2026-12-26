package it.unicam.cs.mpgc.rpg138643.persistenza;

import it.unicam.cs.mpgc.rpg138643.model.Grado;

import java.util.List;
import java.util.Map;

public record DatiSalvataggio(String nomeChef,
                              Grado grado,
                              int stelle,
                              boolean inServizio,
                              int numeroSerata,
                              List<Map<String, Double>> storicoAbituali) {
}
