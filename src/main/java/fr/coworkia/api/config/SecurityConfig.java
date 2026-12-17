package fr.coworkia.api.config;

import fr.coworkia.api.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.http.HttpStatus;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.List;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // activation du CORS
            .cors(Customizer.withDefaults())
            // désactivation du CSRF pour API REST
            .csrf(AbstractHttpConfigurer::disable)
            // configuration sans session serveur
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // erreur d'authentification - utilisateur non authentifié
            .exceptionHandling(exception -> exception
                    // utilisateur non authentifié : 401
                    .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED))
                    // utilisateur authentifié mais sans autorisation : 403
                    .accessDeniedHandler((request, response, accessDeniedException) -> {
                        response.setStatus(HttpStatus.FORBIDDEN.value());
                    })
            )
            // configuration des autorisations HTTP
            .authorizeHttpRequests(auth -> auth
                // Requêtes CORS
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                // Authentification
                .requestMatchers("/api/auth/**").permitAll()
                // Gestion des réservations
                .requestMatchers(HttpMethod.POST, "/api/sites/*/bookings").hasRole("USER")
                .requestMatchers(HttpMethod.GET, "/api/sites/*/bookings/my-bookings").hasRole("USER")
                .requestMatchers(HttpMethod.GET, "/api/sites/*/bookings").hasRole("MANAGER")
                // Administration
                .requestMatchers("/api/manager/**").hasRole("MANAGER")
                // Toutes les autres requêtes nécessitent une authentification
                .anyRequest().authenticated()
            )
            // ajout du filtre JWT
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        // origine autorisée : application Angular
        configuration.setAllowedOrigins(List.of("http://localhost:4200"));
        // méthodes HTTP autorisées
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        // headers autorisés
        configuration.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        // JWT transmis dans le header, pas par cookie
        configuration.setAllowCredentials(false);
        configuration.setMaxAge(3600L);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

}
