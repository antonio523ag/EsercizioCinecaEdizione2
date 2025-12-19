package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.model.Utente;

public interface UtenteService {
    Utente save(Utente utente);
    Utente login(String username, String password);
    Utente findByEmail(String email);
    Utente findById(long id);
}
