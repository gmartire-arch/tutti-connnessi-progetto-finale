package it.tutti.connessi.gestore.biblioteca.model;

import it.tutti.connessi.gestore.biblioteca.model.Articolo;

public class Libro extends Articolo {

	public Libro(int id, String titolo, String autore) {
		super(id, titolo, autore);
	}

	@Override
	public String ottieniTipo() {
		return "Libro";
	}
	
	// Sovrascriviamo il toString per personalizzare la stampa del libro
    @Override
    public String toString() {
        String stato = disponibile ? "Disponibile" : "In Prestito";
        return "[" + id + "] (Libro) " + titolo + " - " + autore + " [" + stato + "]";
    }

	

}
