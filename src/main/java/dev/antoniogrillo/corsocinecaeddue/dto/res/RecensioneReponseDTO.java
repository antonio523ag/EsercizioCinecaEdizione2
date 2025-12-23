package dev.antoniogrillo.corsocinecaeddue.dto.res;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RecensioneReponseDTO {
    private long id;
    private int voto;
    private UtenteResponseDTO utente;
    private PietanzaResponseDTO pietanza;
    private long version;

}
