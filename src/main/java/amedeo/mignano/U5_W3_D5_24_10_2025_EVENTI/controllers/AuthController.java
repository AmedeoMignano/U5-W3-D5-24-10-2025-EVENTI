package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.controllers;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.NotValidException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.LoginDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.LoginResponseDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.UtenteDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services.AuthService;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services.UtentiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @Autowired
    private UtentiService utentiService;

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody @Validated LoginDTO body, BindingResult validation){
        if(validation.hasErrors()){
            List<String> errorMessages = validation.getFieldErrors().stream().
                    map(fieldError -> fieldError.getField() + " : " + fieldError.getDefaultMessage()).toList();
            throw new NotValidException(errorMessages);
        }
        // la mia risposta sarà il token stesso attraverso il metodo che ho creato nel service
        // in cui come parametro passo l'Utente
        return new LoginResponseDTO(authService.checkUtenteAndCreateToken(body));
    }
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Utente postUtente(@RequestBody @Validated UtenteDTO body, BindingResult validation){
        if(validation.hasErrors()){
            List<String> errorMessages = validation.getFieldErrors().stream().
                    map(fieldError -> fieldError.getField() + " :" + fieldError.getDefaultMessage()).toList();
            throw new NotValidException(errorMessages);
        }
        return utentiService.salvaUtente(body);
    }
}