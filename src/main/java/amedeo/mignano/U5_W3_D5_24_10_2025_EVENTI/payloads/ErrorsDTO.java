package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads;


import java.time.LocalDateTime;

public record ErrorsDTO(String message, LocalDateTime timeStamp) {
}
