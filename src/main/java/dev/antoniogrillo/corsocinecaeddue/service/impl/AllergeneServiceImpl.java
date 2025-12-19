package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.model.Allergene;
import dev.antoniogrillo.corsocinecaeddue.repository.AllergeneRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.AllergeneService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AllergeneServiceImpl implements AllergeneService {

    private final AllergeneRepository repo;

    public AllergeneServiceImpl(AllergeneRepository repo) {
        this.repo = repo;
    }

    @Override
    public Allergene findById(long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Allergene save(String allergene) {
       Allergene a=findByNome(allergene);
       if(a!=null)return a;
       a=new Allergene();
       a.setNome(allergene);
       return repo.save(a);
    }

    @Override
    public void deleteById(long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Allergene> findAll() {
        return repo.findAll();
    }
    @Override
    public Allergene findByNome(String nome){
        List<Allergene> allergene=repo.findAll();
        for(Allergene a:allergene) {
            if(a.getNome().equalsIgnoreCase(nome.trim())) return a;
        }
        return null;
    }
}
