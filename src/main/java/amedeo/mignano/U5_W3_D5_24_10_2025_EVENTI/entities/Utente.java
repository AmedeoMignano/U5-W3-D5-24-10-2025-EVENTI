package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

// inizio a creare le varie entità, parto con l'utente
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "utenti")
@JsonIgnoreProperties({"password", "authorities", "enabled", "accountNonLocked", "accountNonExpired", "credentialsNonExpired"})
// per gestire le autorizzazioni utente dovrà implementare l'interfaccia UserDetails
public class Utente implements UserDetails {
    @Setter(AccessLevel.NONE)
    @Id
    @Column(name = "utente_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Ruolo ruolo;

    public Utente(String username, String email, String password, Ruolo ruolo) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.ruolo = ruolo;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // questo metodo mi restituisce una lista di autorities ovvero di ruoli dell'utente
        return List.of(new SimpleGrantedAuthority(this.ruolo.name()));
    }
    @Override
    public String getUsername(){
        return this.username;
    }
}
