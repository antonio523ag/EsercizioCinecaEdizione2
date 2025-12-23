package dev.antoniogrillo.corsocinecaeddue.dto.res;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class PietanzaResponseDTO {
    private String nome;
    private List<IngredienteResponseDTO> ingredienti;
    private long id;

}
