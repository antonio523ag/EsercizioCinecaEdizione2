package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiIngredienteDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.IngredienteResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Ingrediente;

import java.util.List;

public interface IngredienteService {
    IngredienteResponseDTO save(AggiungiIngredienteDTO ingrediente);
    IngredienteResponseDTO findById(long id);
    void deleteById(long id);
    List<IngredienteResponseDTO> findAll();
    IngredienteResponseDTO findByNome(String nome);
}
