package it.unicam.cs.mpgc.rpg138643.persistenza;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public class RepositoryJson implements RepositoryPartita {
    private final Path percorsoFile;
    private final Gson gson;

    public RepositoryJson(Path percorsoFile){
        if (percorsoFile == null) {
            throw new IllegalArgumentException("Il percorso del file non può essere null");
        }
        this.percorsoFile = percorsoFile;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    @Override
    public void salva(DatiSalvataggio dati) {
        if (dati == null) {
            throw new IllegalArgumentException("I dati non possono essere null");
        }
        try {
            Path cartellaPadre = percorsoFile.getParent();
            if (cartellaPadre != null) {
                Files.createDirectories(cartellaPadre);
            }
            String json = gson.toJson(dati);
            Files.writeString(percorsoFile, json);
        } catch (IOException e) {
            throw new UncheckedIOException("Errore durante la scrittura del salvataggio", e);
        }
    }

    @Override
    public Optional<DatiSalvataggio> carica() {
       if (!Files.exists(percorsoFile)){
           return Optional.empty();
       }
        String json;
        try {
            json = Files.readString(percorsoFile);
        } catch (IOException e) {
            throw new UncheckedIOException("Errore durante la lettura del salvataggio", e);
        }

        DatiSalvataggio dati;
        try {
            dati = gson.fromJson(json, DatiSalvataggio.class);
        } catch (RuntimeException e) { // JSON malformato o dati non validi per il record
            throw new IllegalStateException("Il salvataggio è danneggiato", e);
        }

        if (dati == null) { // file vuoto
            throw new IllegalStateException("Il salvataggio è danneggiato");
        }
        return Optional.of(dati);
    }

    @Override
    public void elimina() {
        try {
            Files.deleteIfExists(percorsoFile);
        } catch (IOException e) {
            throw new UncheckedIOException("Errore durante l'eliminazione del salvataggio", e);
        }
    }
}
