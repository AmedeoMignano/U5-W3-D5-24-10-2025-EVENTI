package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.repositories;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventiRepository extends JpaRepository<Evento, Long> {
}
