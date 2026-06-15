package hellospringboot.session14.security;


import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;


@Component
public class JwtProvider {


    @Value("${jwt.secret}")
    private String secret;


    @Value("${jwt.expiration}")
    private long expiration;


    public String generateToken(String username, String role){

        return Jwts.builder()

                // Payload
                .setSubject(username)

                .claim("role", role)

                // thời gian tạo
                .setIssuedAt(new Date())

                // hết hạn
                .setExpiration(
                        new Date(System.currentTimeMillis()+expiration)
                )

                // Signature
                .signWith(
                        SignatureAlgorithm.HS256,
                        secret
                )

                .compact();
    }

}