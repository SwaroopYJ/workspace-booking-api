package com.example.workspaceapi.workSpaceApi.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtility {
    @Value("${secret}")
    private String secret;
    @Value("${expirationInMillies:300000}")
    private Long expirationInMillies;

    public JwtUtility() {
    }

    private Key getSigningKey(){
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public  String generateToken(String username){
        Date now  = new Date();
        Date expiryDate = new Date(now.getTime() + expirationInMillies);

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(getSigningKey())
                .compact();

    }

    public Claims extractAllClaims(String token){
        try{
            return Jwts.parser()
                    .verifyWith((SecretKey) getSigningKey())
                    .build().parseSignedClaims(token)
                    .getPayload();
        }catch (JwtException e){
            throw new RuntimeException("Invalid token!");
        }
    }
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject);
    }

    public boolean isTokenExpired(String token){
        final Date expiryDate = extractClaim(token, Claims::getExpiration);
        return expiryDate.before(new Date());
    }

    public  boolean validateToken(String token, String username){
        final String extractUsername = extractUsername(token);

        return extractUsername.equals(username) && !isTokenExpired(token);
    }







}
