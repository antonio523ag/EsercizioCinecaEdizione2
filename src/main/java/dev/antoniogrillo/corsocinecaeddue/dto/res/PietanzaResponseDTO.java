package dev.antoniogrillo.corsocinecaeddue.dto.res;

import java.util.List;

public class PietanzaResponseDTO {
    private String nome;
    private List<IngredienteResponseDTO> ingredienti;
    private long id;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<IngredienteResponseDTO> getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(List<IngredienteResponseDTO> ingredienti) {
        this.ingredienti = ingredienti;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
