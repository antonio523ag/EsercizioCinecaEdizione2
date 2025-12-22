package dev.antoniogrillo.corsocinecaeddue.mapper;

import dev.antoniogrillo.corsocinecaeddue.dto.res.MessageErrorDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@Component
public class MessageMapper {

    public MessageErrorDTO toMessageErrorDTO(Exception e, WebRequest request){
        MessageErrorDTO messageErrorDTO = new MessageErrorDTO();
        messageErrorDTO.setMessage(e.getMessage());
        messageErrorDTO.setPath(request.getDescription(false));
        messageErrorDTO.setDataOraChiamata(LocalDateTime.now());
        return messageErrorDTO;
    }
}
