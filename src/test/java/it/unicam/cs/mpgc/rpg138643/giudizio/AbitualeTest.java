package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Ingrediente;
import it.unicam.cs.mpgc.rpg138643.model.Piatto;
import it.unicam.cs.mpgc.rpg138643.model.Porzione;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;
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
}