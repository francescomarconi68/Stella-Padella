package it.unicam.cs.mpgc.rpg138643.persistenza;

import java.util.Optional;

public interface RepositoryPartita {
    void salva(DatiSalvataggio dati);
    Optional<DatiSalvataggio> carica();
    void elimina();
}
