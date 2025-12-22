package dev.antoniogrillo.corsocinecaeddue.exception;

import dev.antoniogrillo.corsocinecaeddue.dto.res.MessageErrorDTO;
import dev.antoniogrillo.corsocinecaeddue.mapper.MessageMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.sql.SQLIntegrityConstraintViolationException;

@RestControllerAdvice
public class CustomRestControllerAdvice {

    private final MessageMapper messageMapper;

    public CustomRestControllerAdvice(MessageMapper messageMapper) {
        this.messageMapper = messageMapper;
    }

    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<MessageErrorDTO> sqlIntegrityConstraintViolationExceptionHandler(
            SQLIntegrityConstraintViolationException e, WebRequest request){
        MessageErrorDTO messageErrorDTO = messageMapper.toMessageErrorDTO(e, request);
        return new ResponseEntity<>(messageErrorDTO, HttpStatus.CONFLICT);
    }
}
