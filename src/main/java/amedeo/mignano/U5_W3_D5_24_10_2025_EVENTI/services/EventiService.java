package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Evento;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Ruolo;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.NotFoundException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.UnauthorizedException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.EventoDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.repositories.EventiRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EventiService {
    @Autowired
    private EventiRepository eventiRepository;

    // creo un metodo per la creazione di un evento, questo avrà come parametro un evento e l'utente autenticato
    public Evento creaEvento(EventoDTO payload, Utente autenticato){
        // controllo se l'utente autenticato è un organizzatore altrimenti lancio un errore
        if(!autenticato.getRuolo().equals(Ruolo.ORGANIZZATORE)) throw new AuthorizationDeniedException("Non puoi organizzare eventi");
        Evento newEvento = new Evento(payload.titolo(), payload.descrizione(), payload.luogo(), payload.data(), payload.postiDisponibili());
        newEvento.setOrganizzatore(autenticato);
        Evento salvato = eventiRepository.save(newEvento);
        log.info("Evento " + salvato.getTitolo() + " salvato correttamente");
        return salvato;
    }

    public Page<Evento> findAll(int nPage, int nSize, String sortBy){
        if(nSize > 30) nSize = 30;
        Pageable pageable = PageRequest.of(nPage,nSize, Sort.by(sortBy));
        return eventiRepository.findAll(pageable);
    }
    public Evento findById(Long id){
        return eventiRepository.findById(id).orElseThrow(()-> new NotFoundException(id));
    }
    public Evento findByIdAndUpdate(Long id, EventoDTO payload, Utente autenticato){
        Evento found = this.findById(id);
        if(!autenticato.getRuolo().equals(Ruolo.ORGANIZZATORE)) throw new AuthorizationDeniedException("Non puoi modificare eventi");
        found.setTitolo(payload.titolo());
        found.setDescrizione(payload.descrizione());
        found.setLuogo(payload.luogo());
        found.setData(payload.data());
        found.setPostiDisponibili(payload.postiDisponibili());
        Evento modificato = eventiRepository.save(found);
        log.info("Evento " + modificato.getTitolo() + " modificato corretamente");
        return modificato;
    }

    public void findByIdAndDelete(Long id, Utente autenticato){
        Evento found = this.findById(id);
        if(!autenticato.getRuolo().equals(Ruolo.ORGANIZZATORE)) throw new AuthorizationDeniedException("Non puoi eliminare eventi");
        eventiRepository.delete(found);
    }
}
