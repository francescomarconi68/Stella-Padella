package it.unicam.cs.mpgc.rpg138643.model;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ChefTest {

    @Test
    void preparaConTreIngredientiDaTempoImpiegatoTre() {
        Ingrediente guanciale = new Ingrediente("Guanciale", 7);
        Ingrediente uova = new Ingrediente("Uova", 4);
        Ingrediente pecorino = new Ingrediente("Pecorino", 6);

        Ricetta ricetta = new Ricetta("Carbonara", Set.of(guanciale, uova, pecorino), 5);
        Chef chef = new Chef("Marco", Grado.SOUS_CHEF);

        Piatto piatto = chef.prepara(ricetta, Set.of(guanciale, uova, pecorino), Porzione.MEDIA);
        assertEquals(3, piatto.getTempoImpiegato());
    }

    @Test
    void chefLicenziatoNonPuoPreparare() {
        Ingrediente guanciale = new Ingrediente("Guanciale", 7);
        Ricetta ricetta = new Ricetta("Carbonara", Set.of(guanciale), 3);
        Chef chef = new Chef("Marco", Grado.CHEF_DE_PARTIE);
        chef.licenzia();

        assertThrows(IllegalStateException.class, () ->
                chef.prepara(ricetta, Set.of(guanciale), Porzione.MEDIA));
    }
}
