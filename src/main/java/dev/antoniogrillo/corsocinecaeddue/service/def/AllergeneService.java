package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.model.Allergene;

import java.util.List;

public interface AllergeneService {

    Allergene findById(long id);
    Allergene save(String allergene);
    void deleteById(long id);
    List<Allergene> findAll();
    Allergene findByNome(String nome);
}
