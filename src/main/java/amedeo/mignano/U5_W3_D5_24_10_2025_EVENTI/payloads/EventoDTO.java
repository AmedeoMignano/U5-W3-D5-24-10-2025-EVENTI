package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EventoDTO(
    @NotBlank(message = "Il titolo non può essere vuoto")
    String titolo,
    @NotBlank(message = "La descrizione non può essere vuota")
    String descrizione,
    @NotBlank(message = "Il luogo non può essere vuoto")
    String luogo,
    @NotNull(message = "La data del viaggio è obbligatoria")
    @FutureOrPresent(message = "La data del viaggio non può essere nel passato")
    LocalDate data,
    @Min(value = 1, message = "Non possono esserci meno di un posto disponbile")
    int postiDisponibili
) {
}
