package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.UnauthorizedException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.payloads.LoginDTO;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.security.JwtTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// creo un service per gestire l'autenticazione degli utenti registrati
@Service
public class AuthService {
    @Autowired
    private UtentiService utentiService;
    @Autowired
    private JwtTools jwtTools;
    // importo il PassworEncoder per il match delle password
    @Autowired
    private PasswordEncoder bcrypt;

    // creo un metodo per il controllo dell'utente e la creazione di un token
    public String checkUtenteAndCreateToken(LoginDTO body){
        // controllo mail e password dell'utente
        Utente found = utentiService.findByEmail(body.email());
        if(bcrypt.matches(body.password(), found.getPassword())){
            return jwtTools.createToken(found);
        }else{
            throw new UnauthorizedException("Credenziali Errate");
        }
    }
}
