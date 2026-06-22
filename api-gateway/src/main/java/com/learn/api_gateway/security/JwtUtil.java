package com.learn.api_gateway.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

@Component
public class JwtUtil {

	 private final String SECRET =
	            "LoanManagementSystemSecretKeyLoanManagementSystemSecretKey";

    private SecretKey getKey() {

        return Keys.hmacShaKeyFor(
                SECRET.getBytes(StandardCharsets.UTF_8));
    }
    
   
 

    public Claims extractClaims(
            String token) {

        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public String getRole(String token) {
        return extractClaims(token).get("role", String.class);
    }

    public boolean validateToken(  String token) {


        try {
            extractClaims(token);

            return true;

        } catch (Exception e) {
        	System.out.println(e.getMessage());

            return false;
        }
    }
}
