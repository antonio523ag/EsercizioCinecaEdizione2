package dev.antoniogrillo.corsocinecaeddue.dto.req;

public class ModificaRecensioneDTO {
    private int voto;
    private long idRecensione;

    public int getVoto() {
        return voto;
    }

    public void setVoto(int voto) {
        this.voto = voto;
    }

    public long getIdRecensione() {
        return idRecensione;
    }

    public void setIdRecensione(long idRecensione) {
        this.idRecensione = idRecensione;
    }
}
