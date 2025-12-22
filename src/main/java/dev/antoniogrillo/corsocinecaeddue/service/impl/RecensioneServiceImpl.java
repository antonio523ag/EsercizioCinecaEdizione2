package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.ModificaRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.RecensioneReponseDTO;
import dev.antoniogrillo.corsocinecaeddue.mapper.RecensioneMapper;
import dev.antoniogrillo.corsocinecaeddue.model.Pietanza;
import dev.antoniogrillo.corsocinecaeddue.model.Recensione;
import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import dev.antoniogrillo.corsocinecaeddue.repository.PietanzaRepository;
import dev.antoniogrillo.corsocinecaeddue.repository.RecensioneRepository;
import dev.antoniogrillo.corsocinecaeddue.repository.UtenteRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.RecensioneService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class RecensioneServiceImpl implements RecensioneService {

    private final RecensioneRepository repo;
    private final UtenteRepository utenteRepository;
    private final PietanzaRepository pietanzaRepository;
    private final RecensioneMapper mapper;

    public RecensioneServiceImpl(RecensioneRepository repo, UtenteRepository utenteRepository, PietanzaRepository pietanzaRepository, RecensioneMapper mapper) {
        this.repo = repo;
        this.utenteRepository = utenteRepository;
        this.pietanzaRepository = pietanzaRepository;
        this.mapper = mapper;
    }


    @Override
    public RecensioneReponseDTO findById(long id) {
        Recensione r=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "nessuna recensione con id: "+id));
        return mapper.toRecensioneResponseDTO(r);
    }

    @Override
    public RecensioneReponseDTO update(ModificaRecensioneDTO recensione, long idUtente) {
        Recensione r=repo.findById(recensione.getIdRecensione()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "nessuna recensione con id: "+recensione.getIdRecensione()));
        if(r.getRecensore().getId()!=idUtente) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "non puoi modificare una recensione che non ti appartiene");
        r.setVoto(recensione.getVoto());
        return mapper.toRecensioneResponseDTO(repo.save(r));
    }

    @Override
    public List<RecensioneReponseDTO> findByPietanzaId(long id) {

        return mapper.toRecensioneResponseDTO(repo.findAllByPietanza_Id(id));
    }

    @Override
    public List<RecensioneReponseDTO> findByUtenteId(long id) {
        return mapper.toRecensioneResponseDTO(repo.findAllByUtenteId(id));
    }

    @Override
    public RecensioneReponseDTO save(AggiungiRecensioneDTO recensione, Utente u) {
        Pietanza p=pietanzaRepository.findById(recensione.getIdPietanza()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "nessuna pietanza con id: "+recensione.getIdPietanza()));
        Utente finalU = u;
        u=utenteRepository.findById(u.getId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "nessun utente con id: "+ finalU.getId()));
        Recensione r=new Recensione();
        r.setPietanza(p);
        r.setRecensore(u);
        r.setVoto(recensione.getVoto());
        r=repo.save(r);
        return mapper.toRecensioneResponseDTO(r);
    }
}
