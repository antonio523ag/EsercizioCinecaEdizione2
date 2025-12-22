package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiPietanzaDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.PietanzaResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.mapper.PietanzaMapper;
import dev.antoniogrillo.corsocinecaeddue.model.Ingrediente;
import dev.antoniogrillo.corsocinecaeddue.model.Pietanza;
import dev.antoniogrillo.corsocinecaeddue.repository.IngredienteRepository;
import dev.antoniogrillo.corsocinecaeddue.repository.PietanzaRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.IngredienteService;
import dev.antoniogrillo.corsocinecaeddue.service.def.PietanzaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PietanzaServiceImpl implements PietanzaService {

    private final PietanzaRepository repo;
    private final IngredienteRepository ingredienteRepository;
    private final PietanzaMapper mapper;

    public PietanzaServiceImpl(PietanzaRepository repo, IngredienteRepository ingredienteRepository, PietanzaMapper mapper) {
        this.repo = repo;
        this.ingredienteRepository = ingredienteRepository;
        this.mapper = mapper;
    }


    @Override
    public PietanzaResponseDTO save(AggiungiPietanzaDTO pietanza) {
        if(pietanza.getNome()==null && pietanza.getNome().isBlank())return null;
        Pietanza p1=repo.findByNome(pietanza.getNome()).orElse(null);
        if(p1==null){
            p1=new Pietanza();
            p1.setNome(pietanza.getNome());
            List<Ingrediente> ingredienti=ingredienteRepository.findAllById(pietanza.getIdIngredienti());
            p1.setIngredienti(ingredienti);
            p1=repo.save(p1);
        }
        return mapper.toPietanzaResponseDTO(p1);
    }


    @Override
    public PietanzaResponseDTO findById(long id) {
        Pietanza p= repo.findById(id).orElseThrow(()->new RuntimeException("nessuna pietanza con id: "+id));
        return mapper.toPietanzaResponseDTO(p);
    }

    @Override
    public void deleteById(long id) {
        repo.deleteById(id);
    }

    @Override
    public List<PietanzaResponseDTO> findAll() {
        return mapper.toPietanzaResponseDTO(repo.findAll());
    }

    @Override
    public PietanzaResponseDTO findByNome(String nome) {
        Pietanza p= repo.findByNome(nome).orElseThrow(()->new RuntimeException("nessuna pietanza con nome: "+nome));
        return mapper.toPietanzaResponseDTO(p);
    }
}
