package com.webapp.java.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.InvalidKeyException;
import io.jsonwebtoken.security.SignatureException;

import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.UUID;

@Component
public class JwtUtil {


    
    // Access token validity: 15 minutes (adjust as needed)
    private final long accessTokenValidityMs = 720 * 60 * 1000;
    private JwtConfig jwtConfig;
//    private final RSAPrivateKey privateKey = null;
//    private final RSAPublicKey publicKey = null;
    public JwtUtil(JwtConfig jwtConfig) throws Exception {
    	this.jwtConfig = jwtConfig;
    }

    /**
     * Generate JWT access token
     * @param username user's name
     * @param userId user's id
     * @return signed JWT string
     * @throws Exception 
     * @throws InvalidKeyException 
     */
    public String generateAccessToken(String username, String userId) throws InvalidKeyException, Exception {
        String jti = UUID.randomUUID().toString(); // unique token id

        return Jwts.builder()
                .setSubject(userId)
                .setId(jti)
                .claim("username", username)
                .setIssuer("your-app")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + accessTokenValidityMs))
                .signWith(jwtConfig.getPrivateKey(), SignatureAlgorithm.RS256)
                .compact();
    }

    /**
     * Parse and validate JWT
     * @param token JWT string
     * @return Claims if token is valid
     * @throws JwtException if token is invalid or expired
     */
//    public Claims parseToken(String token) throws JwtException {
//        return Jwts.parserBuilder()
//                .setSigningKey((jwtConfig.getPublicKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }

    /**
     * Check if JWT token is valid
     * @param token JWT string
     * @return true if valid, false otherwise
     */
//    public boolean isTokenValid(String token) {
//        try {
//            parseToken(token);
//            return true;
//        } catch (JwtException ex) {
//            return false;
//        }
//    }

    /**
     * Extract username from JWT
     * @param token JWT string
     * @return username claim
     */
//    public String getUsernameFromToken(String token) {
//        Claims claims = parseToken(token);
//        return claims.get("username", String.class);
//    }

    /**
     * Extract userId from JWT
     * @param token JWT string
     * @return subject (userId)
     * @throws Exception 
     * @throws IllegalArgumentException 
     * @throws MalformedJwtException 
     * @throws UnsupportedJwtException 
     * @throws ExpiredJwtException 
     * @throws SignatureException 
     */
//    public String getUserIdFromToken(String token) {
//        Claims claims = parseToken(token);
//        return claims.getSubject();
//    }
    // ✅ Extract Username
    public String extractUsername(String token) throws SignatureException, ExpiredJwtException, UnsupportedJwtException, MalformedJwtException, IllegalArgumentException, Exception {
        return extractAllClaims(token).getSubject();
    }
    
    public boolean validateToken(String token) {
        try {
//            final String extractedUsername = extractUsername(token);
            return (!isTokenExpired(token));
        } catch (Exception e) {
            return false;
        }
    }
    // ✅ Check Expiry
    private boolean isTokenExpired(String token) throws SignatureException, ExpiredJwtException, UnsupportedJwtException, MalformedJwtException, IllegalArgumentException, Exception {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    // ✅ Extract Claims (with signature validation using PublicKey)
    private Claims extractAllClaims(String token) throws Exception {
//    	System.out.println("JWT Claims:");
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(jwtConfig.getPublicKey())
                    .parseClaimsJws(token)
                    .getBody();

//            System.out.println("JWT Claims: " + claims); // ✅ should print now

            return claims;
        } catch (Exception e) {
//            System.out.println("JWT parsing failed: " + e.getMessage());
            throw e;
        }
    }

}
