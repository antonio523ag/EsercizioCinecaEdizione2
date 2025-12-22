package dev.antoniogrillo.corsocinecaeddue.mapper;

import dev.antoniogrillo.corsocinecaeddue.dto.res.PietanzaResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Pietanza;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PietanzaMapper {

    private final IngredienteMapper ingredientiMapper;

    public PietanzaMapper(IngredienteMapper ingredientiMapper) {
        this.ingredientiMapper = ingredientiMapper;
    }

    public PietanzaResponseDTO toPietanzaResponseDTO(Pietanza pietanza) {
        PietanzaResponseDTO dto = new PietanzaResponseDTO();
        dto.setId(pietanza.getId());
        dto.setNome(pietanza.getNome());
        dto.setIngredienti(ingredientiMapper.toIngredienteResponseDTO(pietanza.getIngredienti()));
        return dto;
    }

    public List<PietanzaResponseDTO> toPietanzaResponseDTO(List<Pietanza> pietanza) {
        if(pietanza==null||pietanza.isEmpty()) return new ArrayList<>();
        return pietanza.stream().map(this::toPietanzaResponseDTO).toList();
    }

    }
