package com.senakaleli.archivia_library.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FORBIDDEN) // 403
public class AccessDeniedException extends RuntimeException {

    private final MessageType messageType;

    public AccessDeniedException(MessageType messageType) {
        super(messageType.getMessage());
        this.messageType = messageType;
    }

    public MessageType getMessageType(){
        return messageType;
    }
}
