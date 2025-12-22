package dev.antoniogrillo.corsocinecaeddue.service.def;


import dev.antoniogrillo.corsocinecaeddue.model.Utente;

public interface TokenGranterService {

    Utente getUtenteByToken(String token);
    String generateToken(Utente u);
}
