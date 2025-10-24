package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Ruolo;
import jakarta.validation.constraints.*;

public record UtenteDTO(
        @NotBlank(message = "L'username è obbligatorio")
        @Size(min = 2, max = 20, message = "Il nome deve avere una grandezza compresa tra 2 e 20 caratteri")
        String username,
        @NotBlank(message = "L'indirizzo e-mail non può essere vuoto")
        @Email(message = "Indirizzo e-mail inserito nel formato sbagliato")
        String email,
        @Pattern(regexp = "(?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,16}$", message = "La password deve contenere da 8 a 16 caratteri, un numero, almeno una minuscola e una maiuscola")
        String password,
        @NotNull(message = "Il ruolo è obbligatorio")
        Ruolo ruolo

) {
}
