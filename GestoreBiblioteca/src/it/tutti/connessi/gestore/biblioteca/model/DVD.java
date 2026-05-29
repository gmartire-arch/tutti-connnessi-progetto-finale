package it.tutti.connessi.gestore.biblioteca.model;

public class DVD extends Articolo {

	public DVD(int id, String titolo, String autore, String casaDiscografica) {
		super(id, titolo, autore);
		this.casaDiscografica = casaDiscografica;
	}

	private String casaDiscografica;

	public String getCasaDiscografica() {
		return casaDiscografica;
	}

	public void setCasaDiscografica(String casaDiscografica) {
		this.casaDiscografica = casaDiscografica;
	}

	@Override
	public String ottieniTipo() {
		return "DVD";
	}
	
	// Sovrascriviamo il toString per personalizzare la stampa del DVD
    @Override
    public String toString() {
        String stato = disponibile ? "Disponibile" : "In Prestito";
        return "[" + id + "] (DVD) " + titolo + " - " + autore + " [" + stato + "]";
    }

	

}
