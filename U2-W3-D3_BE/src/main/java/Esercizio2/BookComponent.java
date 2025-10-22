package Esercizio2;

import java.util.ArrayList;
import java.util.List;

public interface BookComponent {
    void stampa();

    int getNumeroPagine();
}

public class Pagina implements BookComponent {
    private String contenuto;

    public Pagina(String contenuto) {
        this.contenuto = contenuto;
    }

    @Override
    public void stampa() {
        System.out.println("Pagina: " + contenuto);
    }

    @Override
    public int getNumeroPagine() {
        return 1;
    }
}

public class Sezione implements BookComponent {
    private String titolo;
    private List<BookComponent> sottoElementi = new ArrayList<>();

    public Sezione(String titolo) {
        this.titolo = titolo;
    }

    public void aggiungi(BookComponent componente) {
        sottoElementi.add(componente);
    }

    @Override
    public void stampa() {
        System.out.println("Sezione: " + titolo);
        for (BookComponent componente : sottoElementi) {
            componente.stampa();
        }
    }

    @Override
    public int getNumeroPagine() {
        int totale = 0;
        for (BookComponent componente : sottoElementi) {
            totale += componente.getNumeroPagine();
        }
        return totale;
    }
}

