package dev.antoniogrillo.corsocinecaeddue.service.def;

import dev.antoniogrillo.corsocinecaeddue.dto.req.AggiungiRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.req.ModificaRecensioneDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.PaginaRecensioneResponseDTO;
import dev.antoniogrillo.corsocinecaeddue.dto.res.RecensioneReponseDTO;
import dev.antoniogrillo.corsocinecaeddue.model.Utente;

import java.util.List;

public interface RecensioneService {
    RecensioneReponseDTO findById(long id);
    RecensioneReponseDTO update(ModificaRecensioneDTO recensione, long idUtente);
    PaginaRecensioneResponseDTO findByPietanzaId(long id, int numeroPagina);
    PaginaRecensioneResponseDTO findByUtenteId(long id, int numeroPagina);

    RecensioneReponseDTO save(AggiungiRecensioneDTO recensione, Utente u);
}
