package com.senakaleli.archivia_library.handler;

import com.senakaleli.archivia_library.exception.MessageType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
public class ErrorResponse {

    private int httpStatus;
    private String errorCode;
    private String message;
    private LocalDateTime timestamp;
    private String path;
    private Map<String, String> validationErrors;


    public ErrorResponse(HttpStatus httpStatus, MessageType messageType, String path) {
        this.httpStatus = httpStatus.value();
        this.errorCode = messageType.getCode();
        this.message = messageType.getMessage();
        this.path = path;
        this.timestamp = LocalDateTime.now();

    }

    public ErrorResponse(HttpStatus httpStatus, MessageType messageType, String path, Map<String, String> validationErrors){
        this(httpStatus, messageType, path);
        this.validationErrors = validationErrors;
    }
}
