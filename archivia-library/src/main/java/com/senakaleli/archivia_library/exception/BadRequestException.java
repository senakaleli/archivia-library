package com.senakaleli.archivia_library.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST) // 400 - istek yapısı doğru olsa bile içerisindeki veri anlamsız veya iş kurallarına aykırı ise.
public class BadRequestException extends RuntimeException {

    private final MessageType messageType;

    public BadRequestException(MessageType messageType) {
        super(messageType.getMessage());
        this.messageType = messageType;
    }

    public MessageType getMessageType() {
        return messageType;
    }
}
