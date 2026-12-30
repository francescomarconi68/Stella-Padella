package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClienteTest {

    @Test
    void carbonaraConSolaPastaNonSuperaQuattroPerNessunCliente() {
        Ingrediente pasta = new Ingrediente("Pasta", 7);
        Ingrediente guanciale = new Ingrediente("Guanciale", 8);
        Ingrediente uova = new Ingrediente("Uova", 6);
        Ingrediente pecorino = new Ingrediente("Pecorino", 7);
        Ingrediente pepe = new Ingrediente("Pepe", 4);

        Ricetta carbonara = new Ricetta("Carbonara", Set.of(pasta, guanciale, uova, pecorino, pepe), 5);
        Chef chef = new Chef("Marco", Grado.EXECUTIVE_CHEF);

        // Sola pasta (1 su 5 = 20% < 50%), anche con porzione abbondante e tempo minimo
        Piatto solaPasta = chef.prepara(carbonara, Set.of(pasta), Porzione.ABBONDANTE);

        List<Cliente> clienti = List.of( new Critico(), new Abituale(), new Turista());

        for (Cliente cliente : clienti) {
            double voto = cliente.giudica(solaPasta);
            assertTrue(voto <= 4.0,
                    () -> cliente.descrizione() + " ha dato " + voto + " (atteso <= 4.0)");
        }
    }

    @Test
    void sottoclasseCheRestituisceVotoFuoriScalaVieneLimitataTraZeroEDieci() {
        Ingrediente pasta = new Ingrediente("Pasta", 8);
        Ricetta ricetta = new Ricetta("Pasta", Set.of(pasta), 5);
        Piatto piatto = new Piatto(ricetta, Set.of(pasta), Porzione.MEDIA, 5);

        Cliente clienteEstremo = new Cliente(Map.of(new Correttezza(), 1.0)) {
            @Override
            public String descrizione() {
                return "Cliente estremo";
            }

            @Override
            protected double correggi(Piatto p, double votoBase) {
                return 15.0;
            }
        };

        assertEquals(10.0, clienteEstremo.giudica(piatto), 0.001);
    }

}
