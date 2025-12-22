package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.ModificaRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.RecensioneReponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Recensione;
import dev.antoniogrillo.corsocinecaeddue.model.Utente;

import java.util.List;

public interface RecensioneService {
    RecensioneReponseDTO findById(long id);
    RecensioneReponseDTO update(ModificaRecensioneDTO recensione, long idUtente);
    List<RecensioneReponseDTO> findByPietanzaId(long id);
    List<RecensioneReponseDTO> findByUtenteId(long id);

    RecensioneReponseDTO save(AggiungiRecensioneDTO recensione, Utente u);
}
