package fr.coworkia.api.config;

import fr.coworkia.api.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.http.HttpStatus;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public AuthenticationManager authenticationManager(
        AuthenticationConfiguration configuration
    ) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
        throws Exception {
        http
            // désactivation du CSRF pour API REST
            .csrf(AbstractHttpConfigurer::disable)
            // configuration sans session serveur
            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )
            // erreur d'authentification - utilisateur non authentifié
            .exceptionHandling(exception -> exception
                .authenticationEntryPoint(
                    new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
                )
            )
            // configuration des autorisations HTTP
            .authorizeHttpRequests(auth-> auth
                // A SUPPRIMER, POUR TESTS
                .requestMatchers("/api/test/token/**").permitAll()
                .requestMatchers("/api/test/public").permitAll()
                .requestMatchers("/api/test/manager").hasRole("MANAGER")
                .requestMatchers("/api/test/user").hasAnyRole("USER", "MANAGER")
                // endpoints accessibles sans authentification
                .requestMatchers("/api/auth/**").permitAll()
                // endpoints réservés aux managers
                .requestMatchers("/api/manager/**").hasRole("MANAGER")
                // endpoints accessibles aux utilisateurs et managers
                .requestMatchers("/api/user/**")
                .hasAnyRole("USER", "MANAGER")
                // tout le reste avec authentification
                .anyRequest().authenticated()
            )
            // ajout du filtre JWT
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );
        return http.build();
    }
}
