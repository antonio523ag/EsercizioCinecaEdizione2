package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.model.Pietanza;

import java.util.List;

public interface PietanzaService {
    Pietanza save(Pietanza pietanza);
    Pietanza findById(long id);
    void deleteById(long id);
    List<Pietanza> findAll();
    Pietanza findByNome(String nome);
}
