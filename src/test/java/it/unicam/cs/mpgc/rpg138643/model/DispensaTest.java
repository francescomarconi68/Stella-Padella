package it.unicam.cs.mpgc.rpg138643.model;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class DispensaTest {

    @Test
    void cercaTrovaENormalizza() {
        Ingrediente guanciale = new Ingrediente("Guanciale", 7);
        Ingrediente uova = new Ingrediente("Uova", 5);
        Dispensa dispensa = new Dispensa(List.of(guanciale, uova));

        Optional<Ingrediente> risultato = dispensa.cerca("  Guanciale ");

        assertTrue(risultato.isPresent());
        //assertEquals(guanciale, risultato.get());
        assertSame(guanciale, risultato.get());
    }

    @Test
    void cercaNonTrovaERestituisceOptionalVuoto() {
        Ingrediente guanciale = new Ingrediente("Guanciale", 7);
        Dispensa dispensa = new Dispensa(List.of(guanciale));

        Optional<Ingrediente> risultato = dispensa.cerca("caviale");

        assertTrue(risultato.isEmpty());
    }

    @Test
    void dueIngredientiConLoStessoNomeNelCostruttore() {
        Ingrediente guanciale1 = new Ingrediente("Guanciale", 8);
        Ingrediente guanciale2 = new Ingrediente(" guanciale ", 7);

        assertThrows(IllegalArgumentException.class, () -> {
            new Dispensa(List.of(guanciale1, guanciale2));
        });
    }
}
