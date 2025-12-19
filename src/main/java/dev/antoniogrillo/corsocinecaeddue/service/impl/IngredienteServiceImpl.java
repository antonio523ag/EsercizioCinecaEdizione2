package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.model.Allergene;
import dev.antoniogrillo.corsocinecaeddue.model.Ingrediente;
import dev.antoniogrillo.corsocinecaeddue.repository.IngredienteRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.AllergeneService;
import dev.antoniogrillo.corsocinecaeddue.service.def.IngredienteService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class IngredienteServiceImpl implements IngredienteService {

    private final IngredienteRepository repo;
    private final AllergeneService allergeneService;

    public IngredienteServiceImpl(IngredienteRepository repo, AllergeneService allergeneService) {
        this.repo = repo;
        this.allergeneService = allergeneService;
    }

    @Override
    public Ingrediente save(Ingrediente ingrediente) {
        if(ingrediente.getNome()==null && ingrediente.getNome().isBlank())return null;
        Ingrediente i=findByNome(ingrediente.getNome());
        if(i!=null)return i;
        if(ingrediente.getAllergeni()!=null&&!ingrediente.getAllergeni().isEmpty()) {
            List<Allergene> allergeni=new ArrayList<>();
            for(Allergene a:ingrediente.getAllergeni()) {
                Allergene a1=null;
                if(a.getId()>0) a1=allergeneService.findById(a.getId());
                if(a1==null&&(a.getNome()!=null && !a.getNome().isBlank())) a1=allergeneService.findByNome(a.getNome());
                if(a1!=null) allergeni.add(a1);
                else return null;
            }
            ingrediente.setAllergeni(allergeni);
        }
        return repo.save(ingrediente);
    }

    @Override
    public Ingrediente findById(long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void deleteById(long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Ingrediente> findAll() {
        return repo.findAll();
    }

    @Override
    public Ingrediente findByNome(String nome) {
        List<Ingrediente> ingredienti=repo.findAll();
        for(Ingrediente i:ingredienti) {
            if(i.getNome().equalsIgnoreCase(nome.trim())) return i;
        }
        return null;
    }
}
