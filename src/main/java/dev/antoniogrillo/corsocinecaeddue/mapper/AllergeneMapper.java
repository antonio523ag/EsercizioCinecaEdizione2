package dev.antoniogrillo.corsocinecaeddue.mapper;

import dev.antoniogrillo.corsocinecaeddue.dto.res.AllergeneResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Allergene;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AllergeneMapper {

    public AllergeneResponseDTO toAllergeneResponseDTO(Allergene allergene){
        AllergeneResponseDTO dto=new AllergeneResponseDTO();
        dto.setId(allergene.getId());
        dto.setNome(allergene.getNome());
        return dto;
    }

    public List<AllergeneResponseDTO> toAllergeneResponseDTO(List<Allergene> allergene){
        if(allergene==null||allergene.isEmpty()) return new ArrayList<>();
        return allergene.stream().map(this::toAllergeneResponseDTO).toList();
    }
}
