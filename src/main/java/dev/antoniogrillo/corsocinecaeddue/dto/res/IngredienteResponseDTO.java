package dev.antoniogrillo.corsocinecaeddue.dto.res;

import java.util.List;

public class IngredienteResponseDTO {
    private long id;
    private String nome;
    private List<AllergeneResponseDTO> allergeniPresenti;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<AllergeneResponseDTO> getAllergeniPresenti() {
        return allergeniPresenti;
    }

    public void setAllergeniPresenti(List<AllergeneResponseDTO> allergeniPresenti) {
        this.allergeniPresenti = allergeniPresenti;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
