package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.model.Allergene;
import dev.antoniogrillo.corsocinecaeddue.model.Ingrediente;
import dev.antoniogrillo.corsocinecaeddue.model.Pietanza;
import dev.antoniogrillo.corsocinecaeddue.repository.PietanzaRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.IngredienteService;
import dev.antoniogrillo.corsocinecaeddue.service.def.PietanzaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PietanzaServiceImpl implements PietanzaService {

    private final PietanzaRepository repo;
    private final IngredienteService ingredienteService;

    public PietanzaServiceImpl(PietanzaRepository repo, IngredienteService ingredienteService) {
        this.repo = repo;
        this.ingredienteService = ingredienteService;
    }


    @Override
    public Pietanza save(Pietanza pietanza) {
        if(pietanza.getNome()==null && pietanza.getNome().isBlank())return null;
        Pietanza p1=findByNome(pietanza.getNome());
        if(p1!=null)return p1;
        if(pietanza.getIngredienti()!=null&&!pietanza.getIngredienti().isEmpty()) {
            List<Ingrediente> ingredienti=new ArrayList<>();
            for(Ingrediente i:pietanza.getIngredienti()) {
                Ingrediente i1=null;
                if(i.getId()>0) i1=ingredienteService.findById(i.getId());
                if(i1==null&&(i.getNome()!=null && !i.getNome().isBlank())) i1=ingredienteService.findByNome(i.getNome());
                if(i1!=null) ingredienti.add(i1);
                else return null;
            }
            pietanza.setIngredienti(ingredienti);
        }
        return repo.save(pietanza);
    }


    @Override
    public Pietanza findById(long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void deleteById(long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Pietanza> findAll() {
        return repo.findAll();
    }

    @Override
    public Pietanza findByNome(String nome) {
        List<Pietanza> pietanze=repo.findAll();
        for(Pietanza p:pietanze) {
            if(p.getNome().equalsIgnoreCase(nome.trim())) return p;
        }
        return null;
    }
}
