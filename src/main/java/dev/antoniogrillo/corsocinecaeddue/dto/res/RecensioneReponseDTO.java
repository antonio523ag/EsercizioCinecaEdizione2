package dev.antoniogrillo.corsocinecaeddue.dto.res;

public class RecensioneReponseDTO {
    private long id;
    private int voto;
    private UtenteResponseDTO utente;
    private PietanzaResponseDTO pietanza;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getVoto() {
        return voto;
    }

    public void setVoto(int voto) {
        this.voto = voto;
    }

    public UtenteResponseDTO getUtente() {
        return utente;
    }

    public void setUtente(UtenteResponseDTO utente) {
        this.utente = utente;
    }

    public PietanzaResponseDTO getPietanza() {
        return pietanza;
    }

    public void setPietanza(PietanzaResponseDTO pietanza) {
        this.pietanza = pietanza;
    }
}
