package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.model.Recensione;

import java.util.List;

public interface RecensioneService {
    Recensione save(Recensione recensione);
    Recensione findById(long id);
    Recensione update(Recensione recensione);
    List<Recensione> findByPietanzaId(long id);
    List<Recensione> findByUtenteId(long id);

}
