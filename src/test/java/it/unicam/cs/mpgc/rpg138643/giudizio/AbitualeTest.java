package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AbitualeTest {

    @Test
    void penalizzaSeLoStessoPiattoPeggiora() {
        // prepara: ingredienti, ricetta, due piatti
        // esegui: lo STESSO abituale giudica prima un piatto, poi l'altro
        // verifica: assertEquals(atteso, ottenuto, 0.001);

        Ingrediente guanciale = new Ingrediente("Guanciale", 8);
        Ingrediente uova = new Ingrediente("Uova", 8);

        Ricetta carbonara = new Ricetta("Carbonara", Set.of(guanciale, uova), 5);

        Piatto primoPiatto = new Piatto(carbonara, Set.of(guanciale, uova), Porzione.MEDIA, 2);
        Piatto secondoPiatto = new Piatto(carbonara, Set.of(guanciale), Porzione.MEDIA, 2);

        Abituale abituale = new Abituale();

        double votoPrimo = abituale.giudica(primoPiatto);
        double votoSecondo = abituale.giudica(secondoPiatto);


        // Primo piatto: (10*3 + 8*2 + 10*2 + 10*2) / 9 = 86.0 / 9.0 = 9.555...
        double attesoPrimo = 86.0 / 9.0;
        assertEquals(attesoPrimo, votoPrimo, 0.001);

        // Secondo piatto: Correttezza=5, Qualita=4 -> (5*3 + 4*2 + 10*2 + 10*2) / 9 = 63.0 / 9.0 = 7.0 - 1.0 = 6.0
        double penalita = 1.0;
        double attesoSecondo = (63.0 / 9.0) - penalita;
        assertEquals(attesoSecondo, votoSecondo, 0.001);
    }

    @Test
    void nessunaPenalitaAlPrimoAssaggio() {

        Ingrediente guanciale = new Ingrediente("Guanciale", 8);
        Ingrediente uova = new Ingrediente("Uova", 8);
        Ricetta carbonara = new Ricetta("Carbonara", Set.of(guanciale, uova), 5);

        // Piatto incompleto ma è la prima volta che l'abituale lo assaggia
        Piatto piattoImperfetto = new Piatto(carbonara, Set.of(guanciale), Porzione.MEDIA, 2);

        Abituale abituale = new Abituale();

        double votoOttenuto = abituale.giudica(piattoImperfetto);

        // Solo la media pesata: (5*3 + 4*2 + 10*2 + 10*2) / 9 = 63.0 / 9.0 = 7.0, senza penalità
        double attesoSenzaPenalita = 63.0 / 9.0;
        assertEquals(attesoSenzaPenalita, votoOttenuto, 0.001);
    }

    @Test
//    • Correttezza: round(10 * 1/3) = 3 (peso 3)
//    • Qualità: round(8 / 3.0) = 3 (peso 2)
//    • Abbondanza (MEDIA): 10 (peso 2)
//    • TempoAttesa: 10 (peso 2)
//    • votoBase: (3*3 + 3*2 + 10*2 + 10*2) / 9 = 55 / 9 ≈ 6.11
//    • Tetto Template Method: siccome quotaIngredientiCorretti() = 1/3 < 0.5, Cliente.giudica taglia 6.11 esattamente a 4.0
    void limitaVotoAQuattroConMenoDiMetaIngredienti() {
        Ingrediente pasta = new Ingrediente("Pasta", 8);
        Ingrediente guanciale = new Ingrediente("Guanciale", 8);
        Ingrediente pecorino = new Ingrediente("Pecorino", 8);
        Ricetta gricia = new Ricetta("Gricia", Set.of(pasta, guanciale, pecorino), 5);
        Chef chef = new Chef("Marco", Grado.SOUS_CHEF);

        // 1 ingrediente su 3 -> quota = 0.333 < 0.5: votoBase sarebbe 55/9 ≈ 6.11, tagliato a 4.0
        Piatto piattoIncompleto = chef.prepara(gricia, Set.of(guanciale), Porzione.MEDIA);

        Abituale abituale = new Abituale();

        double votoOttenuto = abituale.giudica(piattoIncompleto);

        assertEquals(4.0, votoOttenuto, 0.001);
    }
}