package com.devnet.jacoobstudio.service.authService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoder;
import io.jsonwebtoken.security.Keys;
import io.micrometer.common.util.StringUtils;
import jakarta.persistence.GeneratedValue;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("$jwt.secretKey")
    private String SECRET_KEY;
    @Value("$jwt.Expiration")
    private Long jwtExpiration;
    @Value("$jwt.refresh")
    private Long refresh;


    private final UserDetailsService userDetailsService;

    private Key getSigninKey(){
        byte[] keyBytes = Base64.getDecoder().decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private Claims extractAllClaims(String token){
        return Jwts.parser().verifyWith((SecretKey) getSigninKey())
                .build().
                parseSignedClaims(token)
                .getPayload();
    }

    public <T> T extractClaim(String token, Function<Claims,T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    public boolean isTokenValid(String token, UserDetails userDetails){
        final String username = extractUserName(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
    public String extractUserName(String token){
        return extractClaim(token,Claims::getSubject);
    }
    private Date extractExpriaton(String token){
        return extractClaim(token,Claims::getExpiration);
    }
    private boolean isTokenExpired(String token){
        return extractExpriaton(token).before(new Date());
    }

    public String generateToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(),userDetails);
    }
    public String generateToken(Map<String,Object> extraClaims, UserDetails userDetails){
        return buildToken(extraClaims,userDetails,jwtExpiration);
    }
    public String generateRefreshToken(Map<String,Object> extraClaims, UserDetails userDetails){
        return buildToken(extraClaims,userDetails,refresh);
    }

    public String buildToken(Map<String,Object> extraClaims,UserDetails userDetails,Long jwtExpiration){
        return Jwts.builder()
                    .claims(extraClaims)
                    .signWith(getSigninKey(), SignatureAlgorithm.HS256)
                    .subject(userDetails.getUsername())
                    .issuedAt(new Date(System.currentTimeMillis()))
                    .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
                    .compact();

    }


    public boolean validateToken(String token){
        String userEmail = extractUserName(token);
        if(StringUtils.isNotEmpty(userEmail)&&!isTokenExpired(token)){
            UserDetails userDetails = userDetailsService.loadUserByUsername(userEmail);
            return isTokenValid(token,userDetails);
        }
        return false;
    }


}

