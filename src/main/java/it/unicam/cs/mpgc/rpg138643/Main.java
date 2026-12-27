package it.unicam.cs.mpgc.rpg138643;

import it.unicam.cs.mpgc.rpg138643.model.Partita;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;
import it.unicam.cs.mpgc.rpg138643.model.Ristorante;
import it.unicam.cs.mpgc.rpg138643.persistenza.RepositoryJson;
import it.unicam.cs.mpgc.rpg138643.persistenza.RepositoryPartita;
import it.unicam.cs.mpgc.rpg138643.ui.GiocoConsole;

import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Path percorsoSalvataggio = Path.of(System.getProperty("user.home"),
                ".stella-o-padella",
                "partita.json"
        );

        RepositoryPartita repository = new RepositoryJson(percorsoSalvataggio);
        new GiocoConsole(new Scanner(System.in), repository).avvia();
    }
}
