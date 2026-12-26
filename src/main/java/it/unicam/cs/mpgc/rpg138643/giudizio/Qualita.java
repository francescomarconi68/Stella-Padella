package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Ingrediente;
import it.unicam.cs.mpgc.rpg138643.model.Piatto;

import java.util.Collection;
import java.util.Set;

public class Qualita implements CriterioGiudizio {

    public int valuta(Piatto piatto) {
        Set<Ingrediente> obbligatori = piatto.getRicetta().getIngredientiObbligatori();

        // Somma la qualità degli ingredienti effettivamente usati che appartengono alla ricetta
        int sommaQualita = piatto.getIngredienti().stream()
                .filter(obbligatori::contains)
                .mapToInt(Ingrediente::getQualita)
                .sum();

        double media = (double) sommaQualita / obbligatori.size();
        return (int) Math.round(media);
    }


//    @Override
//    public int valuta(Piatto piatto) {
//        return (int) Math.round(
//                piatto.getIngredienti()
//                        .stream()
//                        .mapToInt(Ingrediente::getQualita)
//                        .average()
//                        .orElse(0)
//        );
//    }
}
