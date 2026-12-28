package it.unicam.cs.mpgc.rpg138643.logica;

import it.unicam.cs.mpgc.rpg138643.giudizio.Cliente;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;

public record Ordine(Cliente cliente, Ricetta ricetta) {
    public Ordine {

        if (cliente == null) {
            throw new IllegalArgumentException("Il cliente non puo' essere null");
        }
        if (ricetta == null) {
            throw new IllegalArgumentException("La ricetta non puo' essere null");
        }
    }
}
