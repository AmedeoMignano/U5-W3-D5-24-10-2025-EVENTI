package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(Long id) {
        super("Risorsa con id " + id + " non trovata");
    }
    public NotFoundException(String message){super(message);}
}
