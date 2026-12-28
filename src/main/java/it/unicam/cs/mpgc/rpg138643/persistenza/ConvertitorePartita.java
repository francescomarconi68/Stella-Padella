package it.unicam.cs.mpgc.rpg138643.persistenza;

import it.unicam.cs.mpgc.rpg138643.giudizio.Abituale;
import it.unicam.cs.mpgc.rpg138643.model.Chef;
import it.unicam.cs.mpgc.rpg138643.logica.Partita;
import it.unicam.cs.mpgc.rpg138643.logica.Ristorante;

import java.util.List;
import java.util.Map;

public class ConvertitorePartita {
    private ConvertitorePartita() {}

    public static DatiSalvataggio esporta(Partita partita) {
        if (partita == null) {
            throw new IllegalArgumentException("La partita non può essere null");
        }

        Chef chef = partita.getChef();

        List<Map<String, Double>> storici = partita.getAbituali().stream()
                .map(Abituale::getStoricoVoti)
                .toList();

        return new DatiSalvataggio(
                chef.getNome(),
                chef.getGrado(),
                chef.getStelle(),
                chef.isInServizio(),
                partita.getNumeroSerata(),
                storici
        );
    }

    public static Partita ripristinaPartita(DatiSalvataggio dati) {
        if (dati == null) {
            throw new IllegalArgumentException("I dati di salvataggio non possono essere null");
        }

        Chef chef = new Chef(dati.nomeChef(), dati.grado(), dati.stelle(), dati.inServizio());

        List<Abituale> abituali = dati.storicoAbituali().stream()
                .map(Abituale::new)
                .toList();

        return Ristorante.creaPartita(chef, abituali, dati.numeroSerata());
    }
}
