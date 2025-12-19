package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.model.Pietanza;
import dev.antoniogrillo.corsocinecaeddue.model.Recensione;
import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import dev.antoniogrillo.corsocinecaeddue.repository.RecensioneRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.PietanzaService;
import dev.antoniogrillo.corsocinecaeddue.service.def.RecensioneService;
import dev.antoniogrillo.corsocinecaeddue.service.def.UtenteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecensioneServiceImpl implements RecensioneService {

    private final RecensioneRepository repo;
    private final UtenteService utenteService;
    private final PietanzaService pietanzaService;

    public RecensioneServiceImpl(RecensioneRepository repo, UtenteService utenteService, PietanzaService pietanzaService) {
        this.repo = repo;
        this.utenteService = utenteService;
        this.pietanzaService = pietanzaService;
    }


    @Override
    public Recensione save(Recensione recensione) {
        if(recensione.getVoto()<1 || recensione.getVoto()>5)return null;
        if(recensione.getRecensore()==null)return null;
        if(recensione.getPietanza()==null)return null;
        Utente u=utenteService.findById(recensione.getRecensore().getId());
        if(u==null)return null;
        Pietanza p=pietanzaService.findById(recensione.getPietanza().getId());
        if(p==null)return null;
        return repo.save(recensione);
    }

    @Override
    public Recensione findById(long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Recensione update(Recensione recensione) {
        if(repo.existsById(recensione.getId()))return repo.save(recensione);
        else return null;
    }

    @Override
    public List<Recensione> findByPietanzaId(long id) {
        Pietanza p=pietanzaService.findById(id);
        if(p==null)return null;
        return p.getRecensioni();
    }

    @Override
    public List<Recensione> findByUtenteId(long id) {
        Utente u=utenteService.findById(id);
        if(u==null)return null;
        return u.getRecensioni();
    }
}
