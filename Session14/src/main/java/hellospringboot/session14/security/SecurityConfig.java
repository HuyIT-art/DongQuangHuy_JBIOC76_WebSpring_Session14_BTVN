package hellospringboot.session14.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
public class SecurityConfig {


    private final JwtAuthenticationFilter jwtAuthenticationFilter;


    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;



    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter,
            JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint
    ){

        this.jwtAuthenticationFilter = jwtAuthenticationFilter;

        this.jwtAuthenticationEntryPoint =
                jwtAuthenticationEntryPoint;

    }



    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {


        http


                .csrf(csrf -> csrf.disable())


                .exceptionHandling(
                        exception -> exception
                                .authenticationEntryPoint(
                                        jwtAuthenticationEntryPoint
                                )
                )


                .authorizeHttpRequests(auth -> auth


                        .requestMatchers("/api/v1/auth/**")
                        .permitAll()


                        .requestMatchers("/api/**")
                        .authenticated()


                        .anyRequest()
                        .permitAll()

                )


                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );


        return http.build();

    }


}

