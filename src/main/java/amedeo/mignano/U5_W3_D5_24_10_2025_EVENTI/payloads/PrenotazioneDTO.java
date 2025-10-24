package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PrenotazioneDTO(
        @NotNull(message = "L'ID dell'evento è obbligatorio")
        Long eventoid
) {
}
