package it.unicam.cs.mpgc.rpg138643.logica;

import it.unicam.cs.mpgc.rpg138643.giudizio.Cliente;
import it.unicam.cs.mpgc.rpg138643.giudizio.Critico;
import it.unicam.cs.mpgc.rpg138643.giudizio.Turista;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeneratoreOrdiniCasuale implements GeneratoreOrdini {
    private static final double PROBABILITA_ABITUALE = 0.4;
    private final Random random;

    public GeneratoreOrdiniCasuale(Random random) {
        if (random == null) {
            throw new IllegalArgumentException("Il generatore Random non può essere null");
        }
        this.random = random;
    }

    @Override
    public List<Ordine> genera(int numeroOrdini, List<Ricetta> ricette, List<? extends Cliente> abituali) {
        if (numeroOrdini <= 0) {
            throw new IllegalArgumentException("Il numero ordini deve essere maggiore di 0");
        }
        if (ricette == null || ricette.isEmpty()) {
            throw new IllegalArgumentException("Il menu delle ricette non può essere vuoto");
        }

        List<Ordine> ordini = new ArrayList<>();
        for (int i = 0; i < numeroOrdini; i++) {
            Ricetta ricettaScelta = ricette.get(random.nextInt(ricette.size()));
            Cliente clienteScelto = creaOPescaCliente(abituali);
            ordini.add(new Ordine(clienteScelto, ricettaScelta));
        }

        return ordini;
    }

    private Cliente creaOPescaCliente(List<? extends Cliente> abituali) {
        if (abituali != null && !abituali.isEmpty() && random.nextDouble() < PROBABILITA_ABITUALE) {
            return abituali.get(random.nextInt(abituali.size()));
        }

        return switch (random.nextInt(2)) {
            case 0 -> new Turista();
            default -> new Critico();
        };
    }
}
