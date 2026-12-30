package it.unicam.cs.mpgc.rpg138643.logica;

import it.unicam.cs.mpgc.rpg138643.model.Chef;
import it.unicam.cs.mpgc.rpg138643.model.Ingrediente;
import it.unicam.cs.mpgc.rpg138643.model.Piatto;
import it.unicam.cs.mpgc.rpg138643.model.Porzione;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Serata {
    private final Chef chef;
    private final List<Ordine> ordini;
    private final List<Double> voti;
    private int indiceCorrente;

    public Serata(Chef chef, List<Ordine> ordini) {
        if (chef == null) {
            throw new  IllegalArgumentException("Lo chef non puo essere null");
        }
        if (ordini == null) {
            throw new  IllegalArgumentException("L'ordine non puo essere null");
        }
        if (ordini.isEmpty()) {
            throw new  IllegalArgumentException("Una serata deve avere almeno un ordine");
        }

        this.chef = chef;
        this.ordini = List.copyOf(ordini);
        this.voti = new ArrayList<>();
        this.indiceCorrente = 0;
    }

    public boolean isFinita() {
        return indiceCorrente >= ordini.size();
    }

    public Ordine ordineCorrente() {
        if (isFinita()) {
            throw new IllegalStateException("La serata è già terminata, nessun ordine da servire");
        }
       return ordini.get(indiceCorrente);
    }

    /**
     * Serve il piatto preparato per l'ordine corrente, registra il voto del cliente
     * e avanza al cliente successivo.
     * @return il voto assegnato dal cliente dell'ordine corrente
     * @throws IllegalStateException se tutti gli ordini della serata sono già stati serviti
     */
    public double servi(Set<Ingrediente> scelti, Porzione porzione) {
        if (isFinita()) {
            throw new IllegalStateException("Non si può servire. La serata è già terminata");
        }
        Ordine ordine = ordineCorrente();
        Piatto piatto = chef.prepara(ordine.ricetta(), scelti, porzione);
        double voto = ordine.cliente().giudica(piatto);

        voti.add(voto);
        indiceCorrente++;

        return voto;
    }

    public Esito esito () {
        if (!isFinita()) {
            throw new IllegalStateException("Non si può calcolare l'esito. La serata non è ancora finita");
        }
        double media = voti.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElseThrow();

        return Esito.daVoto(media);
    }
}