package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Ruolo;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.BadRequestException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.NotFoundException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.UtenteDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.repositories.UtentiRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UtentiService {
    @Autowired
    private UtentiRepository utentiRepository;
    @Autowired
    private PasswordEncoder bcrypt;

    public Utente salvaUtente(UtenteDTO payload){
        utentiRepository.findByEmail(payload.email()).ifPresent(
                utente -> {
                    // qui lancio una eccezione custom se la mail che mi arriva dal payload
                    // è già presente
                    throw new BadRequestException("L' e-mail " + payload.email() + " è già in uso");
                }
        );
        if(utentiRepository.existsByUsername(payload.username()))throw new BadRequestException("Username " + payload.username() + " già in uso");
        if(payload.ruolo() != Ruolo.UTENTE && payload.ruolo() != Ruolo.ORGANIZZATORE){
            throw new BadRequestException("Valore di stato non valido, utilizza UTENTE o ORGANIZZATORE");
        }
        Utente newUt = new Utente(payload.username(), payload.email(), bcrypt.encode(payload.password()), payload.ruolo());
        Utente savedUtente = utentiRepository.save(newUt);
        log.info("Utente " + savedUtente.getUsername() + " salvato correttamente" );
        return savedUtente;
    }
    public Utente findById(Long id){
        return utentiRepository.findById(id).orElseThrow(()-> new NotFoundException(id));
    }
    public Utente findByEmail(String email) {
        return utentiRepository.findByEmail(email).orElseThrow(() -> new NotFoundException("L'utente con email " + email + " non è stato trovato"));
    }
    public Utente findByIdAndUpdate(Long id, UtenteDTO payload){
        Utente found = this.findById(id);
        if(!found.getEmail().equals(payload.email())){
            utentiRepository.findByEmail(payload.email()).ifPresent(dipendente -> {
                throw new BadRequestException("L' e-mail " + payload.email() + " è già in uso");
            });
        }if(!found.getUsername().equals(payload.username())){
            utentiRepository.findByUsername(payload.username()).ifPresent(dipendente -> {
                throw new BadRequestException("L' usernname" + payload.username() + " è già in uso");
            });
        }
        found.setEmail(payload.email());
        found.setPassword(bcrypt.encode(payload.password()));
        found.setUsername(payload.username());
        found.setRuolo(payload.ruolo());
        Utente updatedDipendente = utentiRepository.save(found);
        log.info("Utente " + found.getId() + " aggiornato correttamente");
        return updatedDipendente;
    }
    public void findByIdAndDelete(Long id){
        Utente found = this.findById(id);
        utentiRepository.delete(found);
    }
}
