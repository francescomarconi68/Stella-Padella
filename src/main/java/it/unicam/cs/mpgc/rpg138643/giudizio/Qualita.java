package it.unicam.cs.mpgc.rpg138643.giudizio;

import it.unicam.cs.mpgc.rpg138643.model.Ingrediente;
import it.unicam.cs.mpgc.rpg138643.model.Piatto;

public class Qualita implements CriterioGiudizio {

    @Override
    public int valuta(Piatto piatto) {
        return (int) Math.round(
                piatto.getIngredienti()
                        .stream()
                        .mapToInt(Ingrediente::getQualita)
                        .average()
                        .orElse(0)
        );
    }
}