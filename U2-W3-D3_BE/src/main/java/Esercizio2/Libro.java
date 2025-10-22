package Esercizio2;

import java.util.ArrayList;
import java.util.List;

public class Libro implements BookComponent {
    private String titolo;
    private double prezzo;
    private List<String> autori = new ArrayList<>();
    private List<BookComponent> contenuti = new ArrayList<>();

    public Libro(String titolo, double prezzo) {
        this.titolo = titolo;
        this.prezzo = prezzo;
    }

    public void aggiungiAutore(String autore) {
        autori.add(autore);
    }

    public void aggiungiContenuto(BookComponent componente) {
        contenuti.add(componente);
    }

    public double getPrezzo() {
        return prezzo;
    }

    public List<String> getAutori() {
        return autori;
    }

    @Override
    public void stampa() {
        System.out.println("Libro: " + titolo);
        System.out.println("Autori: " + String.join(", ", autori));
        System.out.println("Prezzo: " + prezzo + "€");
        for (BookComponent componente : contenuti) {
            componente.stampa();
        }
    }

    @Override
    public int getNumeroPagine() {
        int totale = 0;
        for (BookComponent componente : contenuti) {
            totale += componente.getNumeroPagine();
        }
        return totale;
    }
}
