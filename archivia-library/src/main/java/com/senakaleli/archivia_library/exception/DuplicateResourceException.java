package com.senakaleli.archivia_library.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT) // 409
public class DuplicateResourceException extends RuntimeException {

    private final MessageType messageType;

    public DuplicateResourceException(MessageType messageType) {
        super(messageType.getMessage());
        this.messageType = messageType;
    }

    public MessageType getMessageType() {
        return messageType;
    }


}
