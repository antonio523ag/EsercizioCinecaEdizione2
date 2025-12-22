package dev.antoniogrillo.corsocinecaeddue.dto.req;

public class AggiungiRecensioneDTO {
    private int voto;
    private long idPietanza;

    public int getVoto() {
        return voto;
    }

    public void setVoto(int voto) {
        this.voto = voto;
    }

    public long getIdPietanza() {
        return idPietanza;
    }

    public void setIdPietanza(long idPietanza) {
        this.idPietanza = idPietanza;
    }
}
