package amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.security;

import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.entities.Utente;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.exceptions.UnauthorizedException;
import amedeo.mignano.U5_W3_D5_24_10_2025_EVENTI.services.UtentiService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    private UtentiService utentiService;
    @Autowired
    private JwtTools jwtTools;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // prendo l'header della richiesta verificando se esiste
        String authHeader = request.getHeader("Authorization");
        if(authHeader == null || !authHeader.startsWith("Bearer ")) throw new UnauthorizedException("Inserire il token nell'authorization header nel formato giusto!");
        // estraggo il token
        String token = authHeader.replace("Bearer ","");
        // verifico il token
        jwtTools.verifyToken(token);
        // gestisco l'autorizzazione
        // cerco prima l'id dell'utente dal token
        Long dipendenteId = jwtTools.extractIdFromToken(token);
        // trovo l'utente
        Utente found = utentiService.findById(dipendenteId);
        // creo un oggetto Authentication
        Authentication authentication = new UsernamePasswordAuthenticationToken(found, null, found.getAuthorities());
        // setto l'autenticazione nel security context
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request,response);
    }
    // non ha senso che il filtro sia in azione negli endpoint di Login o registrazione
    // quindi lo disattivo facendo l'override del metodo
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return new AntPathMatcher().match("/auth/**", request.getServletPath());
        // Tutti gli endpoint nel controller "/auth/" non verranno controllati dal filtro
    }
}
