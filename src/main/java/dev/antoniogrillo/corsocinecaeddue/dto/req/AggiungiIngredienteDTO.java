package dev.antoniogrillo.corsocinecaeddue.dto.req;

import java.util.List;

public class AggiungiIngredienteDTO {
    private String nome;
    private List<Long> idAllergeni;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Long> getIdAllergeni() {
        return idAllergeni;
    }

    public void setIdAllergeni(List<Long> idAllergeni) {
        this.idAllergeni = idAllergeni;
    }
}
