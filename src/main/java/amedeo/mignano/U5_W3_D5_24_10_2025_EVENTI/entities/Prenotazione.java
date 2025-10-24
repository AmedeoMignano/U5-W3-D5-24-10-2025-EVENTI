package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "prenotazioni")
@JsonIgnoreProperties({"utente"})
public class Prenotazione {
    @Setter(AccessLevel.NONE)
    @Id
    @Column(name = "prenotazione_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "utente_id")
    private Utente utente;
    @ManyToOne
    @JoinColumn(name = "evento_id")
    private Evento evento;
    @Column(nullable = false, name = "data_prenotazione")
    private LocalDate data;

    public Prenotazione(Utente utente, Evento evento, LocalDate data) {
        this.utente = utente;
        this.evento = evento;
        this.data = data;
    }
}
