package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.controllers;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.UtenteDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services.UtentiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/utenti")
public class UtentiController {
    @Autowired
    private UtentiService utentiService;

    // creo tutti gli Endpoint per i profili personali
    @GetMapping("/me")
    public Utente getProfile(@AuthenticationPrincipal Utente currentDipendente){
        return currentDipendente;
    }
    @PutMapping("/me")
    public Utente updateProfile(@AuthenticationPrincipal Utente currentAuthenticatedUser, @RequestBody UtenteDTO payload) {
        return this.utentiService.findByIdAndUpdate(currentAuthenticatedUser.getId(), payload);
    }

    @DeleteMapping("/me")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProfile(@AuthenticationPrincipal Utente currentAuthenticatedUser) {
        this.utentiService.findByIdAndDelete(currentAuthenticatedUser.getId());
    }
}
