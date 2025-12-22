package dev.antoniogrillo.corsocinecaeddue.dto.res;

public class LoginResponseDTO {

    private String token;

    private UtenteResponseDTO utente;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public UtenteResponseDTO getUtente() {
        return utente;
    }

    public void setUtente(UtenteResponseDTO utente) {
        this.utente = utente;
    }
}
