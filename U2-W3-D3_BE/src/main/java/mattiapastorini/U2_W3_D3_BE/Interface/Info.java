package mattiapastorini.U2_W3_D3_BE.Interface;

import java.util.Date;

// Classe incompatibile
public class Info {
    private String nome;
    private String cognome;
    private Date dataDiNascita;

    public Info(String nome, String cognome, Date dataDiNascita) {
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public Date getDataDiNascita() {
        return dataDiNascita;
    }
}
