package it.tutti.connessi.gestore.biblioteca.model;

import it.tutti.connessi.gestore.biblioteca.service.Prestabile;

public abstract class Articolo implements Prestabile {
    protected int id;
    protected String titolo;
    protected String autore;
    protected boolean disponibile;

    public Articolo(int id, String titolo, String autore) {
        this.id = id;
        this.titolo = titolo;
        this.autore = autore;
        this.disponibile = true; // Ogni nuova risorsa è subito disponibile
    }

    // Getter comuni
    public int getId() { return id; }
    public String getTitolo() { return titolo; }
    public boolean isDisponibile() { return disponibile; }
    
    

    public String getAutore() {
		return autore;
	}

	public void setAutore(String autore) {
		this.autore = autore;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public void setDisponibile(boolean disponibile) {
		this.disponibile = disponibile;
	}

	// Implementazione comune delle regole di prestito (Incapsulamento e Logica)
    @Override
    public void presta() {
        if (disponibile) {
            disponibile = false;
            System.out.println("✅ " + ottieniTipo() + " \"" + titolo + "\" preso in prestito con successo.");
        } else {
            System.out.println("❌ Errore: Il " + ottieniTipo().toLowerCase() + " \"" + titolo + "\" è già in prestito.");
        }
    }

    @Override
    public void restituisci() {
        if (!disponibile) {
            disponibile = true;
            System.out.println("↩️ " + ottieniTipo() + " \"" + titolo + "\" restituito correttamente.");
        } else {
            System.out.println("⚠️ Attenzione: Il " + ottieniTipo().toLowerCase() + " \"" + titolo + "\" era già disponibile.");
        }
    }

    // Metodo astratto: ogni figlio dovrà dire che tipo di risorsa è ("Libro", "DVD", etc.)
    public abstract String ottieniTipo();
}


