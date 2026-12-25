package it.unicam.cs.mpgc.rpg138643;

import it.unicam.cs.mpgc.rpg138643.model.Partita;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;
import it.unicam.cs.mpgc.rpg138643.model.Ristorante;
import it.unicam.cs.mpgc.rpg138643.ui.GiocoConsole;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nomeChef = leggiNomeChef(scanner);
        Partita partita = Ristorante.nuovaPartita(nomeChef);
        new GiocoConsole(partita, scanner).avvia();
    }

    private static String leggiNomeChef(Scanner scanner) {
        while (true) {
            System.out.print("Inserisci il nome dello Chef: ");
            String nome = scanner.nextLine().strip();
            if (!nome.isEmpty()) {
                return nome;
            }
            System.out.println("Il nome non può essere vuoto.");
        }
    }
}
