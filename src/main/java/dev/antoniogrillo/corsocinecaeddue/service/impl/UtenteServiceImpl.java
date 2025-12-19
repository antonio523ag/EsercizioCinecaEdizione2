package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import dev.antoniogrillo.corsocinecaeddue.repository.UtenteRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.UtenteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtenteServiceImpl implements UtenteService {

    private final UtenteRepository repo;

    public UtenteServiceImpl(UtenteRepository repo) {
        this.repo = repo;
    }

    @Override
    public Utente save(Utente utente) {
        if(utente.getId() !=0) return null;
        if(utente.getEmail()==null || utente.getEmail().isEmpty()) return null;
        if(utente.getPassword()==null || utente.getPassword().isEmpty()) return null;
        if(utente.getNome()==null || utente.getNome().isEmpty()) return null;
        if(utente.getCognome()==null || utente.getCognome().isEmpty()) return null;
        if(utente.getDataNascita()==null) return null;
        Utente u =findByEmail(utente.getEmail());
        if(u!=null) return null;
        utente.setEmail(utente.getEmail().toLowerCase().trim());
        return repo.save(utente);
    }

    @Override
    public Utente login(String username, String password) {
        Utente u = findByEmail(username);
        if(u==null) return null;
        if(u.getPassword().equals(password)) return u;
        return null;
    }

    @Override
    public Utente findByEmail(String email) {
        List<Utente> utenti=repo.findAll();
        for(Utente u:utenti) {
            if(u.getEmail().equalsIgnoreCase(email.trim())) return u;
        }
        return null;
    }

    @Override
    public Utente findById(long id) {
        return repo.findById(id).orElse(null);
    }
}
