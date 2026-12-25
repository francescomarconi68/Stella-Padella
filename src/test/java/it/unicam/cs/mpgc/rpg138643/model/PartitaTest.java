package it.unicam.cs.mpgc.rpg138643.model;

import it.unicam.cs.mpgc.rpg138643.giudizio.Esito;
import it.unicam.cs.mpgc.rpg138643.giudizio.Turista;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class PartitaTest {

    private Ingrediente guanciale;
    private Ingrediente uova;
    private Ricetta carbonara;
    private Dispensa dispensa;
    private Chef chef;
    private Carriera carriera;
    private GeneratoreOrdini generatoreFisso;

    @BeforeEach
    void setUp() {
        guanciale = new Ingrediente("Guanciale", 10);
        uova = new Ingrediente("Uova", 10);
        carbonara = new Ricetta("Carbonara", Set.of(guanciale, uova), 2);
        dispensa = new Dispensa(List.of(guanciale, uova));
        chef = new Chef("Marco", Grado.SOUS_CHEF);
        carriera = new Carriera();

        //n ordini tutti uguali per un Turista
        generatoreFisso = (n, ricette, abituali) -> Collections.nCopies(n, new Ordine(new Turista(), carbonara));
    }

    @Test
    void serataPerfettaConclusaEApplicaCarrieraEPromuoveChef() {
        Partita partita = new Partita(chef, carriera, dispensa, List.of(carbonara), List.of(), generatoreFisso, 5);

        Serata serata = partita.nuovaSerata();
        serviTutti(serata, Porzione.ABBONDANTE);

        Esito esito = partita.concludiSerata();

        assertEquals(Esito.SUPER, esito);
        assertEquals(Grado.CHEF_DE_CUISINE, chef.getGrado());
    }

    @Test
    void nuovaSerataSenzaAverConclusoLaPrecedenteLanciaEccezione() {
        Partita partita = new Partita(chef, carriera, dispensa, List.of(carbonara), List.of(), generatoreFisso, 5);

        Serata serata = partita.nuovaSerata();
        // Anche servendo tutti e 5 gli ordini (serata.isFinita() == true), senza concludiSerata() deve fallire
        serviTutti(serata, Porzione.ABBONDANTE);

        assertThrows(IllegalStateException.class, partita::nuovaSerata);
    }

    @Test
    void concludiSerataSenzaNessunaSerataAvviataLanciaEccezione() {
        Partita partita = new Partita(chef, carriera, dispensa, List.of(carbonara), List.of(), generatoreFisso, 5);

        assertThrows(IllegalStateException.class, partita::concludiSerata);
    }

    @Test
    void conSerateMassimeUnoDopoSerataMedioLaPartitaEFinita() {
        Partita partita = new Partita(chef, carriera, dispensa, List.of(carbonara), List.of(), generatoreFisso, 1);

        Serata serata = partita.nuovaSerata();
        assertFalse(partita.isFinita()); // Durante l'unica serata la partita è ancora in corso

        // Ingredienti giusti ma porzione PICCOLA per un Turista -> abbassa il voto a esito MEDIO
        // il voto calcolato è (10 * 1 + 10 * 2 + 3* 3 + 10 * 3) / 9 = 69 / 9 ≈ 7.67 = MEDIO
        serviTutti(serata, Porzione.PICCOLA);
        Esito esito = partita.concludiSerata();

        assertEquals(Grado.SOUS_CHEF, chef.getGrado());
        assertEquals(Esito.MEDIO, esito);
        assertTrue(partita.isFinita());
        assertFalse(partita.haVinto());
    }

    private void serviTutti(Serata serata, Porzione porzione) {
        while (!serata.isFinita()) {
            serata.servi(Set.of(guanciale, uova), porzione);
        }
    }
}
