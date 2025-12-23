package dev.antoniogrillo.corsocinecaeddue.mapper;

import dev.antoniogrillo.corsocinecaeddue.dto.res.RecensioneReponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Recensione;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class RecensioneMapper {
    private final UtenteMapper utenteMapper;
    private final PietanzaMapper pietanzaMapper;


    public RecensioneReponseDTO toRecensioneResponseDTO(Recensione recensione){
        RecensioneReponseDTO r= new RecensioneReponseDTO();
        r.setId(recensione.getId());
        r.setVoto(recensione.getVoto());
        r.setUtente(utenteMapper.toUtenteResponseDTO(recensione.getRecensore()));
        r.setPietanza(pietanzaMapper.toPietanzaResponseDTO(recensione.getPietanza()));
        r.setVersion(recensione.getVersion());
        return r;
    }

    public List<RecensioneReponseDTO> toRecensioneResponseDTO(List<Recensione> recensioni){
        if(recensioni==null||recensioni.isEmpty()) return new ArrayList<>();
        return recensioni.stream().map(this::toRecensioneResponseDTO).toList();
    }
}
