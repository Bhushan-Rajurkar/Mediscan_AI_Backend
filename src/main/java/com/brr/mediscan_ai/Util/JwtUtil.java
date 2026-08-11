package com.brr.mediscan_ai.Util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

    @Component
    public class JwtUtil {
        @Value("${jwt.secret:myDefaultSecretKeyThatIsAtLeast256BitsLongForHS256Algorithm}")
        private String secretKey;

        @Value("${jwt.expiration:86400000}") // 24 hours in milliseconds
        private long jwtExpiration;

        // Generate token with email as subject
        public String generateToken(String email) {
            Map<String, Object> claims = new HashMap<>();
            return createToken(claims, email);
        }

        // Generate token with custom claims
        public String generateToken(String email, Map<String, Object> extraClaims) {
            return createToken(extraClaims, email);
        }

        // Create JWT token
        private String createToken(Map<String, Object> claims, String subject) {
            return Jwts.builder()
                    .setClaims(claims)
                    .setSubject(subject)
                    .setIssuedAt(new Date(System.currentTimeMillis()))
                    .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                    .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                    .compact();
        }
        // Get signing key
        private SecretKey getSigningKey() {
            byte[] keyBytes = secretKey.getBytes();
            return Keys.hmacShaKeyFor(keyBytes);
        }



        // Extract username/email from token
        public String extractUsername(String token) {
            return extractClaim(token, Claims::getSubject);
        }

        // Extract expiration date from token
        public Date extractExpiration(String token) {
            return extractClaim(token, Claims::getExpiration);
        }

        // Extract specific claim from token
        public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
            final Claims claims = extractAllClaims(token);
            return claimsResolver.apply(claims);
        }

        // Extract all claims from token
        private Claims extractAllClaims(String token) {
            return Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        }

        // Check if token is expired
        public Boolean isTokenExpired(String token) {
            return extractExpiration(token).before(new Date());
        }

        // Validate token against UserDetails
        public Boolean validateToken(String token, UserDetails userDetails) {
            final String extractedUsername = extractUsername(token);
            return (extractedUsername.equals(userDetails.getUsername()) && !isTokenExpired(token));
        }

    }



