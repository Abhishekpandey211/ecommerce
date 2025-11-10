//package com.abhishek.config;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.security.core.Authentication;
//
//import javax.crypto.SecretKey;
//import java.util.Date;
//
//public class JwtProvider {
//
//    private static final SecretKey key = Keys.hmacShaKeyFor(jwtConstant.SECRET_KEY.getBytes());
//
//    public String generateToken(Authentication auth) {
//
//        long expiration = 864000000L; // 10 days
//
//        return Jwts.builder()
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + expiration))
//                .claim("email", auth.getName())
//                .signWith(key)
//                .compact();
//    }
//
//    public String getEmailFromToken(String email) {
//
//        jwt = jwt.substring(7); // remove "Bearer "
//
//        Claims claims = Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(jwt)
//                .getBody();
//
//        return claims.get("email", String.class);
//    }
//}


package com.abhishek.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtProvider {

    private static final SecretKey key = Keys.hmacShaKeyFor(JwtConstant.SECRET_KEY.getBytes());

    // ✅ 1️⃣ Generate token using Authentication (for signin)
    public String generateToken(Authentication auth) {
        long expiration = 864000000L; // 10 days

        return Jwts.builder()
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .claim("email", auth.getName())
                .signWith(key)
                .compact();
    }

    // ✅ 2️⃣ Generate token using email (for signup)
    public String generateToken(String email) {
        long expiration = 864000000L; // 10 days

        return Jwts.builder()
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .claim("email", email)
                .signWith(key)
                .compact();
    }

    // ✅ Extract email from token
    public String getEmailFromToken(String jwt) {
        jwt = jwt.substring(7); // remove "Bearer " prefix

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(jwt)
                .getBody();

        return claims.get("email", String.class);
    }
}