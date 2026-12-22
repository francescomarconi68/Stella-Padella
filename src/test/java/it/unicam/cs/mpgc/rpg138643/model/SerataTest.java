package it.unicam.cs.mpgc.rpg138643.model;

import it.unicam.cs.mpgc.rpg138643.giudizio.Cliente;
import it.unicam.cs.mpgc.rpg138643.giudizio.Esito;
import it.unicam.cs.mpgc.rpg138643.giudizio.Turista;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class SerataTest {

    private Ingrediente guanciale;
    private Ingrediente uova;
    private Ricetta carbonara;
    private Chef chef;
    private Cliente turista;

    @BeforeEach
    void setUp() {
        guanciale = new Ingrediente("Guanciale", 10);
        uova = new Ingrediente("Uova", 10);
        carbonara = new Ricetta("Carbonara", Set.of(guanciale, uova), 2);
        chef = new Chef("Marco", Grado.SOUS_CHEF);
        turista = new Turista();
    }

    @Test
    void unOrdinePiattoPerfettoTuristaPorzioneAbbondanteEsitoSuper() {
        Ordine ordine = new Ordine(turista, carbonara);
        Serata serata = new Serata(chef, List.of(ordine));

        assertFalse(serata.isFinita());
        assertEquals(ordine, serata.ordineCorrente());

        double voto = serata.servi(Set.of(guanciale, uova), Porzione.ABBONDANTE);

        assertEquals(10.0, voto, 0.01);
        assertTrue(serata.isFinita());
        assertEquals(Esito.SUPER, serata.esito());
    }

    @Test
    void esitoChiamatoPrimaDiServireLanciaEccezione() {
        Ordine ordine = new Ordine(turista, carbonara);
        Serata serata = new Serata(chef, List.of(ordine));

        assertThrows(IllegalStateException.class, serata::esito);
    }

    @Test
    void serviChiamatoDopoUltimoOrdineLanciaEccezione() {
        Ordine ordine = new Ordine(turista, carbonara);
        Serata serata = new Serata(chef, List.of(ordine));


        serata.servi(Set.of(guanciale, uova), Porzione.ABBONDANTE);
        assertTrue(serata.isFinita());

        assertThrows(IllegalStateException.class, () ->
            serata.servi(Set.of(guanciale, uova), Porzione.ABBONDANTE));
    }
}
