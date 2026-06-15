package hellospringboot.session14.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import java.io.IOException;
import java.util.ArrayList;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    @Value("${jwt.secret}")
    private String secret;


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    )
            throws ServletException, IOException {


        String header =
                request.getHeader("Authorization");


        // kiểm tra có Bearer không

        if(header != null && header.startsWith("Bearer ")) {


            String token =
                    header.substring(7);


            try {


                Claims claims =
                        Jwts.parser()
                                .setSigningKey(secret)
                                .parseClaimsJws(token)
                                .getBody();


                String username =
                        claims.getSubject();


                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                new ArrayList<>()
                        );


                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authentication);



            }catch(ExpiredJwtException e){

                System.out.println("Token hết hạn");

            }


            catch(MalformedJwtException e){

                System.out.println("Token sai định dạng");

            }


            catch(Exception e){

                System.out.println("Token lỗi");

            }


        }


        filterChain.doFilter(request,response);

    }

}