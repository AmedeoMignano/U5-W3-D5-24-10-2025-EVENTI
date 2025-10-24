package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.controllers;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Prenotazione;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.NotValidException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.PrenotazioneDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services.PrenotazioniService;
import jakarta.servlet.UnavailableException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prenotazioni")
public class PrenotazioniController {
    @Autowired
    private PrenotazioniService prenotazioniService;

    // faccio un endpoint per tutte le prenotazioni personali
    @GetMapping("/me")
    public List<Prenotazione> getAll(@AuthenticationPrincipal Utente utente){
        return prenotazioniService.getallByUtente(utente);
    }

    // adesso creo quello per effettuare una prenotazione
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyAuthority('UTENTE', 'ORGANIZZATORE')")
    public Prenotazione create(@RequestBody @Validated PrenotazioneDTO body,
                               @AuthenticationPrincipal Utente utente,
                               BindingResult validation){
            if(validation.hasErrors()){
                List<String> errorMessages = validation.getFieldErrors().stream().
                        map(fieldError -> fieldError.getField() + " :" + fieldError.getDefaultMessage()).toList();
                throw new NotValidException(errorMessages);
            }
            return prenotazioniService.prenota(body,utente);
    }

    @DeleteMapping({"/me/{id}"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyAuthority('UTENTE', 'ORGANIZZATORE')")
    public void delete(@AuthenticationPrincipal Utente utente,
                       @PathVariable Long id){
        prenotazioniService.findByIdAndDelete(id, utente);
    }

}
