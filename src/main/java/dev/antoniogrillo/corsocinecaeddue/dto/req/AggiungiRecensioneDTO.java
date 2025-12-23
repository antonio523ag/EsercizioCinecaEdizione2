package dev.antoniogrillo.corsocinecaeddue.dto.req;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AggiungiRecensioneDTO {
    private int voto;
    private long idPietanza;

}
