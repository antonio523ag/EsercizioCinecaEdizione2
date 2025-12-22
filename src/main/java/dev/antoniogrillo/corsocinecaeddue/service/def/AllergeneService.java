package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.dto.res.AllergeneResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Allergene;

import java.util.List;

public interface AllergeneService {

    AllergeneResponseDTO findById(long id);
    AllergeneResponseDTO save(String allergene);
    void deleteById(long id);
    List<AllergeneResponseDTO> findAll();
    AllergeneResponseDTO findByNome(String nome);
}
