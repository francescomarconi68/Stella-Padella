package it.unicam.cs.mpgc.rpg138643.logica;

import it.unicam.cs.mpgc.rpg138643.model.Chef;
import it.unicam.cs.mpgc.rpg138643.model.Grado;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarrieraTest {

    private Carriera carriera;

    @BeforeEach
    void setUp() {
        carriera = new Carriera();
    }

    @Test
    void superConGradoNonPiuAltoPromuovi() {
        Chef chef = new Chef("Marco", Grado.SOUS_CHEF);

        carriera.applica(chef, Esito.SUPER);

        assertEquals(Grado.CHEF_DE_CUISINE, chef.getGrado());
        assertEquals(0, chef.getStelle());
        assertTrue(chef.isInServizio());
    }

    @Test
    void superConExecutiveAggiungeStella() {
        Chef chef = new Chef("Marco", Grado.EXECUTIVE_CHEF);

        carriera.applica(chef, Esito.SUPER);

        assertEquals(Grado.EXECUTIVE_CHEF, chef.getGrado());
        assertEquals(1, chef.getStelle());
        assertTrue(chef.isInServizio());
    }

    @Test
    void medioNessunCambiamento() {
        Chef chef = new Chef("Marco", Grado.CHEF_DE_CUISINE);

        carriera.applica(chef, Esito.MEDIO);

        assertEquals(Grado.CHEF_DE_CUISINE, chef.getGrado());
        assertEquals(0, chef.getStelle());
        assertTrue(chef.isInServizio());
    }

    @Test
    void scarsoConGradoDiMezzoRetrocede() {
        Chef chef = new Chef("Marco", Grado.SOUS_CHEF);

        carriera.applica(chef, Esito.SCARSO);

        assertEquals(Grado.CHEF_DE_PARTIE, chef.getGrado());
        assertEquals(0, chef.getStelle());
        assertTrue(chef.isInServizio());
    }

    @Test
    void scarsoConGradoPiuBassoLicenzia() {
        Chef chef = new Chef("Marco", Grado.CHEF_DE_PARTIE);

        carriera.applica(chef, Esito.SCARSO);

        assertFalse(chef.isInServizio());
        assertEquals(Grado.CHEF_DE_PARTIE, chef.getGrado());
    }

    @Test
    void scarsoConExecutiveConStellePerdeStella() {
        Chef chef = new Chef("Marco", Grado.EXECUTIVE_CHEF);
        chef.aggiungiStella();
        chef.aggiungiStella();

        carriera.applica(chef, Esito.SCARSO);

        assertEquals(Grado.EXECUTIVE_CHEF, chef.getGrado());
        assertEquals(1, chef.getStelle());
        assertTrue(chef.isInServizio());
    }

    @Test
    void scarsoConExecutiveSenzaStelleRetrocede() {
        Chef chef = new Chef("Marco", Grado.EXECUTIVE_CHEF);

        carriera.applica(chef, Esito.SCARSO);

        assertEquals(Grado.CHEF_DE_CUISINE, chef.getGrado());
        assertEquals(0, chef.getStelle());
        assertTrue(chef.isInServizio());

    }

    @Test
    void chefLicenziatoNonPuoEssereGiudicato() {
        Chef chef = new Chef("Marco", Grado.CHEF_DE_PARTIE);
        chef.licenzia();

        assertThrows(IllegalStateException.class,
                () -> carriera.applica(chef, Esito.SUPER));
    }

    @Test
    void haVintoConTreStelleEInServizio() {
        Chef chef = new Chef("Marco", Grado.EXECUTIVE_CHEF);
        chef.aggiungiStella();
        chef.aggiungiStella();

        assertFalse(carriera.haVinto(chef));

        carriera.applica(chef, Esito.SUPER);

        assertEquals(Grado.EXECUTIVE_CHEF, chef.getGrado());
        assertEquals(3, chef.getStelle());
        assertTrue(carriera.haVinto(chef));
    }
}