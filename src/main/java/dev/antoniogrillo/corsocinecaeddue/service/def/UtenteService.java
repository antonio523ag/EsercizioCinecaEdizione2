package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.dto.req.LoginRequestDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.RegistraUtenteDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.LoginResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.UtenteResponseDTO;

import java.util.List;

public interface UtenteService {
    UtenteResponseDTO save(RegistraUtenteDTO utente);
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);

    UtenteResponseDTO saveAdmin(RegistraUtenteDTO utente);

    List<UtenteResponseDTO> findAll();

    UtenteResponseDTO promuovi(long id);
}
