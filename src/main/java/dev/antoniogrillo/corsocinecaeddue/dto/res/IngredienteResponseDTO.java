package dev.antoniogrillo.corsocinecaeddue.dto.res;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class IngredienteResponseDTO {
    private long id;
    private String nome;
    private List<AllergeneResponseDTO> allergeniPresenti;

}
