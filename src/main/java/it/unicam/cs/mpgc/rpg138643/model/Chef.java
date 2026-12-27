package it.unicam.cs.mpgc.rpg138643.model;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Chef {
    private final String nome;
    private Grado grado;
    private int stelle;
    private boolean inServizio;

    public Chef(String nome, Grado grado) {
        this(nome, grado, 0, true);
    }

    public Chef(String nome, Grado gradoIniziale, int stelle, boolean inServizio) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome non valido");
        }
        if (gradoIniziale == null) {
            throw new IllegalArgumentException("Il grado non può essere null");
        }
        if (stelle < 0) {
            throw new IllegalArgumentException("Le stelle non possono essere negative");
        }
        if (stelle > 0 && !gradoIniziale.isPiuAlto()) {
            throw new IllegalArgumentException("Solo lo chef al grado più alto può avere le stelle");
        }

        this.nome = nome;
        this.grado = gradoIniziale;
        this.stelle = stelle;
        this.inServizio = inServizio;
    }

    private void verificaInServizio() {
        if (!this.inServizio) {
            throw new IllegalStateException("Operazione non consentita: lo chef " + nome + " è stato licenziato");
        }
    }

    public Piatto prepara(Ricetta ricetta, Set<Ingrediente> scelti, Porzione porzione) {
        verificaInServizio();
        if (scelti == null) {
            throw new IllegalArgumentException("Gli ingredienti scelti non possono essere null");
        }

        int tempoImpiegato = scelti.size();
        return new Piatto(ricetta, scelti, porzione, tempoImpiegato);
    }

    public void promuovi() {
        verificaInServizio();
        if (this.grado.isPiuAlto()) {
            throw new IllegalStateException("Lo chef è già al grado più alto");
        }
        this.grado = grado.successivo();
    }

    public void retrocedi() {
        verificaInServizio();
        if (this.grado.isPiuBasso()) {
            throw new IllegalStateException("Lo chef è già al grado più basso");
        }
        this.grado = grado.precedente();
    }

    public void aggiungiStella() {
        verificaInServizio();
        if (!this.grado.isPiuAlto()) {
            throw new IllegalStateException("Solo un Executive Chef può guadagnare stelle");
        }
        this.stelle++;
    }

    public void perdiStella() {
        verificaInServizio();
        if (this.stelle <= 0) {
            throw new IllegalStateException("Lo chef non ha stelle da perdere");
        }
        this.stelle--;
    }

    public void licenzia() {
        verificaInServizio();
        this.inServizio = false;
    }

    public String getNome() {
        return nome;
    }

    public Grado getGrado() {
        return grado;
    }

    public int getStelle() {
        return stelle;
    }

    public boolean isInServizio() {
        return inServizio;
    }
}
