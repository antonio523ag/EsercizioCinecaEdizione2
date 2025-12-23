package dev.antoniogrillo.corsocinecaeddue.dto.req;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ModificaRecensioneDTO {
    private int voto;
    private long idRecensione;
    private long version;

}
