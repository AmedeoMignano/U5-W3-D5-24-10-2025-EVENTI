package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Evento;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Prenotazione;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.BadRequestException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.NotAvailableException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.NotFoundException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.PrenotazioneDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.repositories.EventiRepository;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.repositories.PrenotazioniRepository;
import jakarta.servlet.UnavailableException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Slf4j
public class PrenotazioniService {
    @Autowired
    private PrenotazioniRepository prenotazioniRepository;
    @Autowired
    private EventiService eventiService;
    @Autowired
    private EventiRepository eventiRepository;

    // per salvare una prenotazione accedo ad un evento tramite id e all'utente autenticato
    public Prenotazione prenota(PrenotazioneDTO payload, Utente autenticato)  {
        // trovo l'evento
        Evento found = eventiService.findById(payload.eventoid());
        // controllo i posti disponibili
        if(found.getPostiDisponibili() <= 0){
            throw new NotAvailableException("Posti Esauriti");
        }

        if (prenotazioniRepository.existsByUtenteAndEvento(autenticato,found)){
            throw new BadRequestException("Hai già prenotato per questo evento");
        }
        // diminuisco i posti disponibili
        found.setPostiDisponibili(found.getPostiDisponibili() - 1);
        eventiRepository.save(found);
        Prenotazione newP = new Prenotazione(autenticato,found, LocalDate.now());
        Prenotazione salvata = prenotazioniRepository.save(newP);
        log.info("Prenotazione per " + salvata.getEvento().getTitolo() + " effettuata correttamente");
        return salvata;
    }
    public Prenotazione findById(Long id){
        return prenotazioniRepository.findById(id).orElseThrow(()-> new NotFoundException(id));
    }

    // creo un metodo per cancellare la prenotazione
    public void findByIdAndDelete(Long id, Utente autenticato){
        Prenotazione found = this.findById(id);
        // faccio un controllo sull'id dell'utente
        if(!found.getUtente().getId().equals(autenticato.getId())){
            throw new AuthorizationDeniedException("Non puoi cancellare questo elemento");
        }
        // recupero l'evento per ritornare il posto liberato
        Evento event = found.getEvento();
        event.setPostiDisponibili(event.getPostiDisponibili() +  1);
        prenotazioniRepository.delete(found);
    }
    // creo un metodo che mi restituisce tutte le prenotazioni del singolo utente
    public List<Prenotazione> getallByUtente(Utente utente){
        return prenotazioniRepository.findByUtente(utente);
    }
}
