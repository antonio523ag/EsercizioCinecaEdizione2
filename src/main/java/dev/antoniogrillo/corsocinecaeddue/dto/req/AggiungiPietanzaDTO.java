package dev.antoniogrillo.corsocinecaeddue.dto.req;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class AggiungiPietanzaDTO {
    private String nome;
    private List<Long> idIngredienti;

}
