package dev.antoniogrillo.corsocinecaeddue.mapper;

import dev.antoniogrillo.corsocinecaeddue.dto.req.RegistraUtenteDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.UtenteResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UtenteMapper {

    public Utente toUtente(RegistraUtenteDTO utenteDTO){
        Utente utente = new Utente();
        utente.setEmail(utenteDTO.getUsername());
        utente.setPassword(utenteDTO.getPassword());
        utente.setCognome(utenteDTO.getCognome());
        utente.setNome(utenteDTO.getNome());
        utente.setDataNascita(utenteDTO.getDataDiNascita());
        return utente;
    }

    public UtenteResponseDTO toUtenteResponseDTO(Utente utente){
        UtenteResponseDTO utenteResponseDTO = new UtenteResponseDTO();
        utenteResponseDTO.setId(utente.getId());
        utenteResponseDTO.setUsername(utente.getEmail());
        utenteResponseDTO.setNome(utente.getNome());
        utenteResponseDTO.setCognome(utente.getCognome());
        utenteResponseDTO.setDataDiNascita(utente.getDataNascita());
        utenteResponseDTO.setRuolo(utente.getRuolo().name().toLowerCase());
        return utenteResponseDTO;
    }

    public List<UtenteResponseDTO> toUtenteResponseDTOList(List<Utente> utenti){
        if(utenti==null||utenti.isEmpty()) return new ArrayList<>();
        return utenti.stream().map(this::toUtenteResponseDTO).toList();
    }
}
