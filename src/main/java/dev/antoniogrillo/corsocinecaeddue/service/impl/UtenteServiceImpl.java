package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.dto.req.CambiaPasswordRequestDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.LoginRequestDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.RegistraUtenteDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.LoginResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.UtenteResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.mapper.UtenteMapper;
import dev.antoniogrillo.corsocinecaeddue.model.Ruolo;
import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import dev.antoniogrillo.corsocinecaeddue.repository.UtenteRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.TokenGranterService;
import dev.antoniogrillo.corsocinecaeddue.service.def.UtenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UtenteServiceImpl implements UtenteService {

    private final UtenteRepository repo;
    private final UtenteMapper mapper;
    private final TokenGranterService tokenGranter;



    @Override
    public UtenteResponseDTO save(RegistraUtenteDTO utente) {
        return save(utente,Ruolo.UTENTE);
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        Utente u = repo.findByEmailAndPassword(request.getUsername(), request.getPassword()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"username o password errati"));
        LoginResponseDTO l=new LoginResponseDTO();
        l.setToken(tokenGranter.generateToken(u));
        l.setUtente(mapper.toUtenteResponseDTO(u));
        return l;
    }

    @Override
    public UtenteResponseDTO saveAdmin(RegistraUtenteDTO utente) {
        return save(utente,Ruolo.ADMIN);
    }

    @Override
    public List<UtenteResponseDTO> findAll() {
        return mapper.toUtenteResponseDTOList(repo.findAll());
    }

    @Override
    public UtenteResponseDTO promuovi(long id) {
        Utente u=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"utente non trovato"));
        u.setRuolo(Ruolo.ADMIN);
        u=repo.save(u);
        return mapper.toUtenteResponseDTO(u);
    }

    @Override
    public void cambiaPassword(CambiaPasswordRequestDTO request, long idUtente) {
        Utente u=repo.findById(idUtente).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"utente non trovato"));
        if(request.getPassword()==null||request.getPassword().isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"password non valida");
        if(!request.getPassword().equals(request.getConfermaPassword())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"password non valida");
        u.setPassword(request.getPassword());
        repo.save(u);
    }

    private UtenteResponseDTO save(RegistraUtenteDTO utente,Ruolo ruolo){
        chekUtente(utente);
        Utente u=mapper.toUtente(utente);
        u.setRuolo(ruolo);
        u=repo.save(u);
        return mapper.toUtenteResponseDTO(u);
    }

    private void chekUtente(RegistraUtenteDTO utente){
        if(utente.getUsername()==null || utente.getUsername().isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"username non valido");
        if(utente.getPassword()==null || utente.getPassword().isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"password non valida");
        if(utente.getNome()==null || utente.getNome().isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"nome non valido");
        if(utente.getCognome()==null || utente.getCognome().isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"cognome non valido");
        if(utente.getDataDiNascita()==null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"data di nascita non valida");
        if(!utente.getPassword().equals(utente.getPasswordRipetuta())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"password non corrispondono");
    }
}
