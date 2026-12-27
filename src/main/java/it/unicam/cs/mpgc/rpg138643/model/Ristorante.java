package it.unicam.cs.mpgc.rpg138643.model;

import it.unicam.cs.mpgc.rpg138643.giudizio.Abituale;
import it.unicam.cs.mpgc.rpg138643.giudizio.Cliente;
import it.unicam.cs.mpgc.rpg138643.persistenza.DatiSalvataggio;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class Ristorante {
    private static final int SERATE_MASSIME = 10;

    private Ristorante() {}

    public static Partita nuovaPartita(String nomeChef) {
        List<Abituale> abituali = List.of(new Abituale(), new Abituale(), new Abituale());
        Chef chef = new Chef(nomeChef, Grado.CHEF_DE_PARTIE);
        return creaPartita(chef, abituali, 0);
    }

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

        return creaPartita(chef, abituali, dati.numeroSerata());
    }

    private static Partita creaPartita(Chef chef, List<Abituale> abituali, int numeroSerataIniziale) {
        Ingrediente pasta = new Ingrediente("Pasta", 7);
        Ingrediente guanciale = new Ingrediente("Guanciale", 8);
        Ingrediente uova = new Ingrediente("Uova", 7);
        Ingrediente pecorino = new Ingrediente("Pecorino", 8);
        Ingrediente pepe = new Ingrediente("Pepe", 6);
        Ingrediente pomodoro = new Ingrediente("Pomodoro", 7);
        Ingrediente funghiPorcini = new Ingrediente("Funghi Porcini", 9);
        Ingrediente tartufoNero = new Ingrediente("Tartufo Nero", 10);

        Dispensa dispensa = new Dispensa(List.of(
                pasta, guanciale, uova, pecorino, pepe, pomodoro, funghiPorcini, tartufoNero
        ));

        Ricetta carbonara = new Ricetta("Carbonara", Set.of(pasta, guanciale, uova, pecorino, pepe), 5);
        Ricetta amatriciana = new Ricetta("Amatriciana", Set.of(pasta, guanciale, pecorino, pomodoro), 4);
        Ricetta gricia = new Ricetta("Gricia", Set.of(pasta, guanciale, pecorino, pepe), 4);
        Ricetta boscaiola = new Ricetta("Boscaiola", Set.of(pasta, funghiPorcini, tartufoNero), 3);

        List<Ricetta> menu = List.of(carbonara, amatriciana, gricia, boscaiola);

        return new Partita(
                chef,
                new Carriera(),
                dispensa,
                menu,
                abituali,
                new GeneratoreOrdiniCasuale(new Random()),
                SERATE_MASSIME,
                numeroSerataIniziale
        );
    }
}
