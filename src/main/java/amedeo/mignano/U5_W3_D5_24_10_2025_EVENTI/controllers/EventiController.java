package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.controllers;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Evento;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.NotValidException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.EventoDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services.EventiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventi")
public class EventiController {
    @Autowired
    private EventiService eventiService;

    @GetMapping
    public Page<Evento> findAll(@RequestParam(defaultValue = "0") int pNumber,
                                @RequestParam(defaultValue = "10") int nSize,
                                @RequestParam(defaultValue = "id") String sortBy){
        return eventiService.findAll(pNumber, nSize, sortBy);
    }

    // qui devo gestire l'autorizzazione per la creazione, la modifica e la eliminazione
    // di un evento
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAuthority('ORGANIZZATORE')")
    public Evento createEvento(@RequestBody @Validated EventoDTO body,
                               @AuthenticationPrincipal Utente autenticato,
                               BindingResult validation){
        if(validation.hasErrors()){
            List<String> errorMessages = validation.getFieldErrors().stream().
                    map(fieldError -> fieldError.getField() + " :" + fieldError.getDefaultMessage()).toList();
            throw new NotValidException(errorMessages);
        }
       return eventiService.creaEvento(body, autenticato);
    }
    @PutMapping("{id}")
    @PreAuthorize("hasAuthority('ORGANIZZATORE')")
    public Evento updateEvento(@PathVariable Long id,
                               @RequestBody @Validated EventoDTO body,
                               @AuthenticationPrincipal Utente autenticato,
                               BindingResult validation){
        if(validation.hasErrors()){
            List<String> errorMessages = validation.getFieldErrors().stream().
                    map(fieldError -> fieldError.getField() + " :" + fieldError.getDefaultMessage()).toList();
            throw new NotValidException(errorMessages);
        }
        return eventiService.findByIdAndUpdate(id, body, autenticato);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAuthority('ORGANIZZATORE')")
    public void deleteEvento(@PathVariable Long id,
                             @AuthenticationPrincipal Utente autenticato){
        eventiService.findByIdAndDelete(id, autenticato);
    }
    // fino a qui sembra funzionare tutto
    // adesso vado a gestire le funzioni sulle prenotazioni

}
