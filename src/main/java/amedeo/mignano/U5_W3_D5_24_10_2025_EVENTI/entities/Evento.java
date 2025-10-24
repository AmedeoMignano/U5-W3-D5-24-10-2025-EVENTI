package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "eventi")
public class Evento {
    @Setter(AccessLevel.NONE)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "evento_id")
    private Long id;
    @Column(nullable = false)
    private String titolo;
    @Column(nullable = false)
    private String descrizione;
    @Column(nullable = false)
    private LocalDate data;
    @Column(nullable = false)
    private int capienza;
    @Column(nullable = false, name = "posti_riservati")
    private int postiRiservati;
    // l'evento deve avere un riferimento al creatore quindi lo relaziono con una many to one
    // seguendo il ragionamento fatto e verificabile nel mio diagramma
    @ManyToOne
    @JoinColumn(name = "organizzatore_id")
    private Utente organizzatore;

    public Evento(String titolo, String descrizione, LocalDate data, int capienza, int postiRiservati, Utente organizzatore) {
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.data = data;
        this.capienza = capienza;
        this.postiRiservati = postiRiservati;
        this.organizzatore = organizzatore;
    }
}
