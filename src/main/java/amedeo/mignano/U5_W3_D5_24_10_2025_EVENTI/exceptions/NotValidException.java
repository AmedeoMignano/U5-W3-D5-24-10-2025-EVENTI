package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions;

import lombok.Getter;

import java.util.List;

@Getter
public class NotValidException extends RuntimeException {
    private List<String> errorMessages;
    public NotValidException(List<String> errorMessages) {
        super("Errori di validazione trovati");
        this.errorMessages = errorMessages;
    }
}
