package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.repositories;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Evento;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Prenotazione;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PrenotazioniRepository extends JpaRepository<Prenotazione, Long> {
    // creo una query per filtrare le prenotazioni per utente e per filtrarle
    // per evento e utente, in maniera da permettere poi ai singoli utenti
    // di poter vedere le proprie prenotazioni e poter in seguito eliminarle.
    List<Prenotazione> findByUtente(Utente utente);
    Optional<Prenotazione> findByUtenteAndEvento(Utente utente, Evento evento);
    boolean existsByUtenteAndEvento(Utente utente, Evento evento);
}
