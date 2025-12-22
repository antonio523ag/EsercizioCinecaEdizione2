package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.dto.res.AllergeneResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.mapper.AllergeneMapper;
import dev.antoniogrillo.corsocinecaeddue.model.Allergene;
import dev.antoniogrillo.corsocinecaeddue.repository.AllergeneRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.AllergeneService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AllergeneServiceImpl implements AllergeneService {

    private final AllergeneRepository repo;
    private final AllergeneMapper mapper;

    public AllergeneServiceImpl(AllergeneRepository repo,AllergeneMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public AllergeneResponseDTO findById(long id) {
        Allergene a =repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "nessun allergene con id: "+id));
        return mapper.toAllergeneResponseDTO(a);
    }

    @Override
    public AllergeneResponseDTO save(String allergene) {
       Allergene a=repo.findByNome(allergene.toLowerCase().trim()).orElse(null);
        if(a==null) {
            a = new Allergene();
            a.setNome(allergene.toLowerCase().trim());
            a = repo.save(a);
        }
       return mapper.toAllergeneResponseDTO(a);
    }

    @Override
    public void deleteById(long id) {
        repo.deleteById(id);
    }

    @Override
    public List<AllergeneResponseDTO> findAll() {
        return mapper.toAllergeneResponseDTO(repo.findAll());
    }

    @Override
    public AllergeneResponseDTO findByNome(String nome){
        Allergene a= repo.findByNome(nome).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "nessun allergene con nome: "+nome));
        return mapper.toAllergeneResponseDTO(a);
    }
}
