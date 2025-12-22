package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiIngredienteDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.IngredienteResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.mapper.IngredienteMapper;
import dev.antoniogrillo.corsocinecaeddue.model.Allergene;
import dev.antoniogrillo.corsocinecaeddue.model.Ingrediente;
import dev.antoniogrillo.corsocinecaeddue.repository.AllergeneRepository;
import dev.antoniogrillo.corsocinecaeddue.repository.IngredienteRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.IngredienteService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IngredienteServiceImpl implements IngredienteService {

    private final IngredienteRepository repo;
    private final AllergeneRepository allergeneRepository;
    private final IngredienteMapper mapper;

    public IngredienteServiceImpl(IngredienteRepository repo, AllergeneRepository allergeneRepository, IngredienteMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
        this.allergeneRepository=allergeneRepository;
    }

    @Override
    public IngredienteResponseDTO save(AggiungiIngredienteDTO ingrediente) {
        if(ingrediente.getNome()==null && ingrediente.getNome().isBlank())return null;
        Ingrediente i=repo.findByNome(ingrediente.getNome()).orElse(null);
        if(i!=null)return mapper.toIngredienteResponseDTO(i);
        i=new Ingrediente();
        i.setNome(ingrediente.getNome());
        if(ingrediente.getIdAllergeni()!=null&&!ingrediente.getIdAllergeni().isEmpty()) {
            List<Allergene> allergeni=allergeneRepository.findAllById(ingrediente.getIdAllergeni());
            i.setAllergeni(allergeni);
        }
        i= repo.save(i);
        return mapper.toIngredienteResponseDTO(i);
    }

    @Override
    public IngredienteResponseDTO findById(long id) {
        Ingrediente i= repo.findById(id).orElseThrow(()->new RuntimeException("nessun ingrediente con id: "+id));
        return mapper.toIngredienteResponseDTO(i);
    }

    @Override
    public void deleteById(long id) {
        repo.deleteById(id);
    }

    @Override
    public List<IngredienteResponseDTO> findAll() {
        List<Ingrediente> i= repo.findAll();
        return mapper.toIngredienteResponseDTO(i);
    }

    @Override
    public IngredienteResponseDTO findByNome(String nome) {
        Ingrediente i=repo.findByNome(nome).orElseThrow(()->new RuntimeException("nessun ingrediente con nome: "+nome));
        return mapper.toIngredienteResponseDTO(i);
    }
}
