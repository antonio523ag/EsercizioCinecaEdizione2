package dev.antoniogrillo.corsocinecaeddue.service.impl;

import dev.antoniogrillo.corsocinecaeddue.model.Utente;
import dev.antoniogrillo.corsocinecaeddue.repository.UtenteRepository;
import dev.antoniogrillo.corsocinecaeddue.service.def.TokenGranterService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class TokenGranterImpl implements TokenGranterService {

    private final UtenteRepository utenteRepo;

    public TokenGranterImpl(UtenteRepository utenteRepo) {
        this.utenteRepo = utenteRepo;
    }

    @Value("${custom.tag.chiave}")
    private String miaChiave;

    private SecretKey getChiave(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(miaChiave));
    }





    @Override
    public Utente getUtenteByToken(String token) {
        Utente u=null;
        try{
        u = getUtente(token);
        }catch(JwtException e){
            return null;
        }
        if(u==null) return null;
        Date dataScadenza=getClaims(token).getExpiration();
        if(dataScadenza.before(new Date())) return null;
        return u;
    }

    private Utente getUtente(String token){
        String email=getClaims(token).getSubject();
        return utenteRepo.findByEmail(email).orElse(null);
    }

    private Claims getClaims(String token){
        JwtParser p =Jwts.parser()
                .verifyWith(getChiave())
                .build();
        Claims c=(Claims)p.parse(token).getPayload();
        return c;
    }

    @Override
    public String generateToken(Utente u) {
        long durata = 1000l * 60 * 10;
        String token= Jwts.builder()
                .claims()
                    .add("ruolo",u.getRuolo())
                    .subject(u.getEmail())
                    .issuedAt(new Date(System.currentTimeMillis()))
                    .expiration(new Date(System.currentTimeMillis()+durata))
                .and()
                .signWith(getChiave())
                .compact();
        return token;
    }
}
