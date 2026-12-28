package it.unicam.cs.mpgc.rpg138643.logica;

import it.unicam.cs.mpgc.rpg138643.giudizio.Abituale;
import it.unicam.cs.mpgc.rpg138643.model.Chef;
import it.unicam.cs.mpgc.rpg138643.model.Dispensa;
import it.unicam.cs.mpgc.rpg138643.model.Ricetta;

import java.util.List;

public class Partita {
    private static final int ORDINI_PER_SERATA = 5;

    private final Chef chef;
    private final Carriera carriera;
    private final Dispensa dispensa;
    private final List<Ricetta> ricette;
    private final List<Abituale> abituali;
    private final GeneratoreOrdini generatore;
    private final int serateMassime;

    private int numeroSerata;
    private Serata serataCorrente;

    public Partita(Chef chef,
                   Carriera carriera,
                   Dispensa dispensa,
                   List<Ricetta> ricette,
                   List<Abituale> abituali,
                   GeneratoreOrdini generatore,
                   int serateMassime) {
        this(chef, carriera, dispensa, ricette, abituali, generatore, serateMassime, 0);
    }

    public Partita(Chef chef,
                   Carriera carriera,
                   Dispensa dispensa,
                   List<Ricetta> ricette,
                   List<Abituale> abituali,
                   GeneratoreOrdini generatore,
                   int serateMassime,
                   int numeroSerataIniziale) {

        if (chef == null) {
            throw new IllegalArgumentException("Lo chef non può essere null");
        }
        if (carriera == null) {
            throw new IllegalArgumentException("La carriera non può essere null");
        }
        if (dispensa == null) {
            throw new IllegalArgumentException("La dispensa non può essere null");
        }
        if (ricette == null || ricette.isEmpty()) {
            throw new IllegalArgumentException("Il menu delle ricette non può essere vuoto");
        }
        if (abituali == null) {
            throw new IllegalArgumentException("I clienti abituali non possono essere null");
        }
        if (generatore == null) {
            throw new IllegalArgumentException("Il generatore non può essere null");
        }
        if (serateMassime <= 0) {
            throw new IllegalArgumentException("Le serate massime devono essere maggiori di 0");
        }
        if (numeroSerataIniziale < 0 || numeroSerataIniziale > serateMassime) {
            throw new IllegalArgumentException("Il numero di serata iniziale deve essere tra 0 e " + serateMassime);
        }

        this.chef = chef;
        this.carriera = carriera;
        this.dispensa = dispensa;
        this.ricette = List.copyOf(ricette);
        this.abituali = List.copyOf(abituali);
        this.generatore = generatore;
        this.serateMassime = serateMassime;
        this.numeroSerata = numeroSerataIniziale;
        this.serataCorrente = null;
    }

    public List<Abituale> getAbituali() {
        return abituali;
    }

    public boolean isFinita() {
        boolean vinto = carriera.haVinto(chef);
        boolean licenziato = !chef.isInServizio();
        boolean tempoScaduto = (serataCorrente == null) && (numeroSerata >= serateMassime);

        return vinto || licenziato || tempoScaduto;
    }

    public Serata nuovaSerata() {
        if (isFinita()) {
            throw new IllegalStateException("La partita è già terminata");
        }
        if (serataCorrente != null) {
            throw new IllegalStateException("Devi prima concludere la serata corrente");
        }
        numeroSerata++;
        List<Ordine> ordini = generatore.genera(ORDINI_PER_SERATA, ricette, abituali);
        serataCorrente = new Serata(chef, ordini);
        return serataCorrente;
    }

    public Esito concludiSerata() {
        if (serataCorrente == null || !serataCorrente.isFinita()) {
            throw new IllegalStateException("nessuna serata terminata da concludere");
        }
        Esito esito = serataCorrente.esito();
        carriera.applica(chef, esito);
        serataCorrente = null;
        return esito;
    }

    public int getSerateMassime() {
        return serateMassime;
    }

    public boolean haVinto() {
        return carriera.haVinto(chef);
    }

    public Chef getChef() {
        return chef;
    }

    public Dispensa getDispensa() {
        return dispensa;
    }

    public int getNumeroSerata() {
        return numeroSerata;
    }
}
