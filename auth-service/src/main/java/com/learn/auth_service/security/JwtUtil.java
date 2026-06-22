package com.learn.auth_service.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

import java.util.Date;

import javax.crypto.SecretKey;

@Component
public class JwtUtil {

    private final String SECRET =
            "LoanManagementSystemSecretKeyLoanManagementSystemSecretKey";

    private final long EXPIRATION = 86400000;
    
    private SecretKey getSigningKey() {
      return Keys.hmacShaKeyFor(
    		  SECRET.getBytes(StandardCharsets.UTF_8));
  }

//    private Key getKey() {
//        return Keys.hmacShaKeyFor(
//                SECRET.getBytes()
//        );
//    }

    public String generateToken(
            String email,
            String role) {

        return Jwts.builder()
                .subject(email)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration( new Date( System.currentTimeMillis() + 86400000))
                .signWith(getSigningKey())
                .compact();
    }

//    public String generateToken(String email) {
//
//        return Jwts.builder()
//                .subject(email)
//                .issuedAt(new Date())
//                .expiration(new Date(System.currentTimeMillis() + EXPIRATION ))
//                .signWith(getSigningKey())
//                .compact();
//    }
    
    public String extractUsername(String token) {
      return extractClaims(token).getSubject();
  }

  public boolean validateToken(String token, UserDetails userDetails) {

      String username = extractUsername(token);

      return username.equals(userDetails.getUsername())
              && !isTokenExpired(token);
  }

  private boolean isTokenExpired(String token) {
      return extractClaims(token)
              .getExpiration()
              .before(new Date());
  }

  private Claims extractClaims(String token) {

      return Jwts.parser()
              .verifyWith(getSigningKey())
              .build()
              .parseSignedClaims(token)
              .getPayload();
  }

//    public String extractUsername(String token) {
//    	
//        return Jwts.parserBuilder()
  
//                .setSigningKey(getKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getSubject();
//    }
//
//    public boolean validateToken(String token) {
//
//        try {
//            Jwts.parserBuilder()
//                    .setSigningKey(getKey())
//                    .build()
//                    .parseClaimsJws(token);
//
//            return true;
//
//        } catch (Exception e) {
//            return false;
//        }
//    }
  
}












//@Component
//public class JwtUtil {
//
//    @Value("${jwt.secret}")
//    private String secret;
//
//    @Value("${jwt.expiration}")
//    private long expiration;
//
//    private SecretKey getSigningKey() {
//        return Keys.hmacShaKeyFor(
//                secret.getBytes(StandardCharsets.UTF_8));
//    }
//
//    public String generateToken(UserDetails userDetails) {
//
//        return Jwts.builder()
//                .subject(userDetails.getUsername())
//                .issuedAt(new Date())
//                .expiration(new Date(System.currentTimeMillis() + expiration))
//                .signWith(getSigningKey())
//                .compact();
//    }
//
//    public String extractUsername(String token) {
//        return extractClaims(token).getSubject();
//    }
//
//    public boolean validateToken(String token, UserDetails userDetails) {
//
//        String username = extractUsername(token);
//
//        return username.equals(userDetails.getUsername())
//                && !isTokenExpired(token);
//    }
//
//    private boolean isTokenExpired(String token) {
//        return extractClaims(token)
//                .getExpiration()
//                .before(new Date());
//    }
//
//    private Claims extractClaims(String token) {
//
//        return Jwts.parser()
//                .verifyWith(getSigningKey())
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//}
