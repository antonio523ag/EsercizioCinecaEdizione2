package dev.antoniogrillo.corsocinecaeddue.dto.res;

import java.time.LocalDateTime;

public class MessageErrorDTO {
    private String message;
    private LocalDateTime dataOraChiamata;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getDataOraChiamata() {
        return dataOraChiamata;
    }

    public void setDataOraChiamata(LocalDateTime dataOraChiamata) {
        this.dataOraChiamata = dataOraChiamata;
    }
}
