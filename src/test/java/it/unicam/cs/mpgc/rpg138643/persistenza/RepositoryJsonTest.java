package it.unicam.cs.mpgc.rpg138643.persistenza;

import it.unicam.cs.mpgc.rpg138643.model.Grado;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryJsonTest {
    @TempDir
    Path tempDir;

    @Test
    void salvaERicaricaRestituisceRecordUgualeAllOriginale() {
        // Usa anche una sottocartella non ancora esistente per testare Files.createDirectories
        Path fileSalvataggio = tempDir.resolve("sottocartella").resolve("partita.json");
        RepositoryPartita repository = new RepositoryJson(fileSalvataggio);

        DatiSalvataggio originale = new DatiSalvataggio(
                "Marco",
                Grado.EXECUTIVE_CHEF,
                2,
                true,
                4,
                List.of(
                        Map.of("Carbonara", 8.5, "Gricia", 7.0),
                        Map.of(),
                        Map.of("Boscaiola", 9.2)
                )
        );

        repository.salva(originale);
        assertTrue(Files.exists(fileSalvataggio));

        Optional<DatiSalvataggio> caricato = repository.carica();
        assertTrue(caricato.isPresent());
        assertEquals(originale, caricato.get());
    }

    @Test
    void caricaSuFileInesistenteRestituisceEmpty() {
        Path fileAssente = tempDir.resolve("inesistente.json");
        RepositoryPartita repository = new RepositoryJson(fileAssente);

        assertEquals(Optional.empty(), repository.carica());
    }

    @Test
    void eliminaRimuoveIlFileEsistente() {
        Path fileSalvataggio = tempDir.resolve("partita.json");
        RepositoryPartita repository = new RepositoryJson(fileSalvataggio);

        DatiSalvataggio dati = new DatiSalvataggio(
                "Marco", Grado.SOUS_CHEF, 0, true, 1, List.of()
        );

        repository.salva(dati);
        assertTrue(Files.exists(fileSalvataggio));

        repository.elimina();
        assertFalse(Files.exists(fileSalvataggio));
        assertTrue(repository.carica().isEmpty());
    }

    @Test
    void caricaSuFileDanneggiatoLanciaEccezione() throws Exception {
        Path fileCorrotto = tempDir.resolve("corrotto.json");
        Files.writeString(fileCorrotto, "{ nomeChef: \"Marco\", json_troncato...");
        RepositoryPartita repository = new RepositoryJson(fileCorrotto);

        IllegalStateException ex = assertThrows(IllegalStateException.class, repository::carica);
        assertEquals("Il salvataggio è danneggiato", ex.getMessage());
    }

    @Test
    void datiSalvataggioEProfondamenteImmutabile() {
        Map<String, Double> mappaMutabile = new java.util.HashMap<>();
        mappaMutabile.put("Carbonara", 8.0);
        List<Map<String, Double>> listaMutabile = new java.util.ArrayList<>();
        listaMutabile.add(mappaMutabile);

        DatiSalvataggio dati = new DatiSalvataggio("Marco", Grado.EXECUTIVE_CHEF, 1, true, 2, listaMutabile);

        // Modifico le collezioni originali dopo aver creato il record
        mappaMutabile.put("Gricia", 9.0);
        listaMutabile.clear();

        // Il record non deve essere stato alterato
        assertEquals(1, dati.storicoAbituali().size());
        assertEquals(1, dati.storicoAbituali().get(0).size());
        assertThrows(UnsupportedOperationException.class, () -> dati.storicoAbituali().get(0).put("Test", 5.0));
    }

    @Test
    void jsonValidoMaIncompletoVieneSegnalato() throws IOException {
        Path file = tempDir.resolve("partita.json");
        Files.writeString(file, "{\"nomeChef\": \"Marco\"}");
        RepositoryPartita repository = new RepositoryJson(file);

        assertThrows(IllegalStateException.class, repository::carica);
    }
}
