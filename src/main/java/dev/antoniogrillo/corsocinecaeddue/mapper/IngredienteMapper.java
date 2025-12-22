package dev.antoniogrillo.corsocinecaeddue.mapper;

import dev.antoniogrillo.corsocinecaeddue.dto.res.IngredienteResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Ingrediente;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class IngredienteMapper {

    private final AllergeneMapper allergeneMapper;

    public IngredienteMapper(AllergeneMapper allergeneMapper) {
        this.allergeneMapper = allergeneMapper;
    }

    public IngredienteResponseDTO toIngredienteResponseDTO(Ingrediente ingrediente){
        IngredienteResponseDTO dto=new IngredienteResponseDTO();
        dto.setId(ingrediente.getId());
        dto.setNome(ingrediente.getNome());
        dto.setAllergeniPresenti(allergeneMapper.toAllergeneResponseDTO(ingrediente.getAllergeni()));
        return dto;
    }
    public List<IngredienteResponseDTO> toIngredienteResponseDTO(List<Ingrediente> ingrediente){
        if(ingrediente==null||ingrediente.isEmpty()) return new ArrayList<>();
        return ingrediente.stream().map(this::toIngredienteResponseDTO).toList();
    }

}
