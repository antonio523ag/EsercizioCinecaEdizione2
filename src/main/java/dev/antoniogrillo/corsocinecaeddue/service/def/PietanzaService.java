package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiPietanzaDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.PietanzaResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Pietanza;

import java.util.List;

public interface PietanzaService {
    PietanzaResponseDTO save(AggiungiPietanzaDTO pietanza);
    PietanzaResponseDTO findById(long id);
    void deleteById(long id);
    List<PietanzaResponseDTO> findAll();
    PietanzaResponseDTO findByNome(String nome);
}
