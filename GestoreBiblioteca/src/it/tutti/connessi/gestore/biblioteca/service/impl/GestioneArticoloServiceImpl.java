package it.tutti.connessi.gestore.biblioteca.service.impl;

import java.util.ArrayList;

import it.tutti.connessi.gestore.biblioteca.model.Articolo;
import it.tutti.connessi.gestore.biblioteca.model.DVD;
import it.tutti.connessi.gestore.biblioteca.model.Libro;

public class GestioneArticoloServiceImpl {

// Il nostro "Database" temporaneo in memoria
private ArrayList<Articolo> inventario = new ArrayList<>();
private int prossimoId = 1; // Contatore per generare ID automatici

// [CREATE] Aggiungere un libro
public void aggiungiArticolo(String titolo, String autore, String tipo, String casaDisc) {
	
	switch (tipo) {
	case "LIBRO": {
		Libro nuovoLibro = new Libro(prossimoId, titolo, autore);
        inventario.add(nuovoLibro);
        System.out.println("✅ Libro aggiunto con successo! ID assegnato: " + prossimoId);
        prossimoId++;
        break;
	}
	case "DVD": {
		DVD nuovoDVD = new DVD(prossimoId, titolo, autore, casaDisc);
        inventario.add(nuovoDVD);
        System.out.println("✅ DVD aggiunto con successo! ID assegnato: " + prossimoId);
        prossimoId++;
        break;
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + tipo);
	}
	
    
}



// [READ] Mostrare tutti i libri
public void mostraArticoli() {
    if (inventario.isEmpty()) {
        System.out.println("📭 La biblioteca è vuota.");
        return;
    }
    System.out.println("\n--- Elenco Articoli in Biblioteca ---");
    for (Articolo l : inventario) {
        System.out.println(l); // Chiama automaticamente il metodo toString()
    }
}

// [UPDATE] Modificare i dati di un libro esistente tramite ID
public void modificaArticolo(int id, String nuovoTitolo, String nuovoAutore, String casaDisc) {
    Articolo risorsa = trovaArticoloPerId(id);

    if (risorsa == null) {
        System.out.println("❌ ID " + id + " non trovato. Impossibile modificare.");
        return;
    }

    // 1. Modifichiamo il titolo (valido per qualsiasi risorsa)
    risorsa.setTitolo(nuovoTitolo);

    // 2. Modifichiamo l'autore, MA solo se la risorsa è effettivamente un Libro!
    if (risorsa instanceof Libro) {
        Libro libro = (Libro) risorsa; // Cast: trasformiamo la risorsa generica in Libro
        libro.setAutore(nuovoAutore);
        System.out.println("📝 Libro ID " + id + " modificato con successo!");
    } else if (risorsa instanceof DVD) {
    	DVD libro = (DVD) risorsa; // Cast: trasformiamo la risorsa generica in Libro
        libro.setAutore(nuovoAutore);
        libro.setCasaDiscografica(casaDisc);
        System.out.println("📝 DVD ID " + id + " modificato con successo!");
    }
    else {
        System.out.println("⚠️ La risorsa trovata non è un Libro. Modificato solo il titolo.");
    }
}

// Gestisce il prestito sfruttando l'interfaccia/classe astratta
public void prestaRisorsa(int id) {
    Articolo r = trovaArticoloPerId(id);
    if (r != null) {
        r.presta(); // Il metodo ereditato dall'interfaccia sa cosa fare
    } else {
        System.out.println("❌ ID " + id + " non trovato nell'inventario.");
    }
}

// Gestisce la restituzione
public void restituisciRisorsa(int id) {
    Articolo r = trovaArticoloPerId(id);
    if (r != null) {
        r.restituisci();
    } else {
        System.out.println("❌ ID " + id + " non trovato nell'inventario.");
    }
}

// [DELETE] Eliminare un libro tramite ID
public void eliminaArticolo(int id) {
	Articolo articolo = trovaArticoloPerId(id);
    if (articolo != null) {
        inventario.remove(articolo);
        System.out.println("🗑️ Articolo rimosso dall'inventario.");
    } else {
        System.out.println("❌ Errore: Impossibile eliminare. ID non trovato.");
    }
}

// Metodo di utilità interno per cercare un libro nell'ArrayList
private Articolo trovaArticoloPerId(int id) {
    for (Articolo l : inventario) {
        if (l.getId() == id) {
            return l; // Trovato!
        }
    }
    return null; // Non trovato
}

}
