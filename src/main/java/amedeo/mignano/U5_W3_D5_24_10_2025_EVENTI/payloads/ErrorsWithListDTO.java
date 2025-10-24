package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorsWithListDTO(String message, LocalDateTime timeStamp, List<String> errorMessages) {
}
