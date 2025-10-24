package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// creo una classe di configurazione per gestire la security filter chain di Spring Security e per
// avere un metodo che gestisca l'encoding delle password
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
// questo permette di avere regole di autorizzazione specifiche per i vari ENDPOINT
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity.formLogin(formLogin -> formLogin.disable());
        httpSecurity.csrf(csrf -> csrf.disable());
        httpSecurity.sessionManagement(sessions -> sessions.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        httpSecurity.authorizeHttpRequests(req -> req.requestMatchers("/**").permitAll());
        return httpSecurity.build();
    }
    @Bean
    // creiamo un metodo che sfrutti il BwCrypt per gestire l'encoding delle nostre password
    // attraverso un algoritmo SaltedHash
    public PasswordEncoder getBwCrypt(){
        return new BCryptPasswordEncoder(12);
    }
}
