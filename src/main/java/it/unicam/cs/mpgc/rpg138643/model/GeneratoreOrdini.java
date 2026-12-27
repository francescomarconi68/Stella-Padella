package it.unicam.cs.mpgc.rpg138643.model;

import it.unicam.cs.mpgc.rpg138643.giudizio.Cliente;

import java.util.List;

@FunctionalInterface
public interface GeneratoreOrdini {
   List<Ordine> genera(int numeroOrdini, List<Ricetta> ricette, List<? extends Cliente> abituali);
}
