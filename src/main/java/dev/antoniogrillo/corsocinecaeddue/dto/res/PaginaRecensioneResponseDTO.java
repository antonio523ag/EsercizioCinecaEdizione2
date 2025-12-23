package dev.antoniogrillo.corsocinecaeddue.dto.res;

import lombok.Data;

import java.util.List;

@Data
public class PaginaRecensioneResponseDTO {

    private int numeroPagina;
    private int numeroElementi;
    private long numeroTotaleElementi;
    private int numeroTotalePagine;
    private List<RecensioneReponseDTO> recensioni;
}
