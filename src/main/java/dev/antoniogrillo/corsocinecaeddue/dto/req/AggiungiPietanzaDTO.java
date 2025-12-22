package dev.antoniogrillo.corsocinecaeddue.dto.req;

import java.util.List;

public class AggiungiPietanzaDTO {
    private String nome;
    private List<Long> idIngredienti;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Long> getIdIngredienti() {
        return idIngredienti;
    }

    public void setIdIngredienti(List<Long> idIngredienti) {
        this.idIngredienti = idIngredienti;
    }
}
