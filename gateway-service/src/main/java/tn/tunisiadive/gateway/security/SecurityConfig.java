package tn.tunisiadive.gateway.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http,
                                                        TokenConverterProperties properties) {
        // Adaptation du convertisseur du TP5 au filtre réactif du TP8.
        KeycloakJwtTokenConverter converter = new KeycloakJwtTokenConverter(properties);
        ReactiveJwtAuthenticationConverterAdapter adapter =
                new ReactiveJwtAuthenticationConverterAdapter(converter);

        return http.csrf(csrf -> csrf.disable())
                .authorizeExchange(ex -> ex
                        .pathMatchers("/dive-service/api/sessions/*/reserve").denyAll()
                        .pathMatchers(HttpMethod.GET, "/dive-service/api/sessions/*/passengers")
                            .hasAnyRole("ADMIN", "CENTER_MANAGER")
                        .pathMatchers(HttpMethod.GET, "/center-service/api/centers/**",
                                "/center-service/api/sites/**", "/dive-service/api/sessions",
                                "/dive-service/api/sessions/*")
                            .hasAnyRole("ADMIN", "CENTER_MANAGER", "DIVER")
                        .pathMatchers(HttpMethod.POST, "/center-service/api/centers",
                                "/center-service/api/sites", "/dive-service/api/sessions")
                            .hasAnyRole("ADMIN", "CENTER_MANAGER")
                        .pathMatchers(HttpMethod.POST, "/booking-service/api/bookings")
                            .hasAnyRole("DIVER", "ADMIN")
                        .pathMatchers("/booking-service/api/divers/**", "/booking-service/api/bookings/**")
                            .hasRole("ADMIN")
                        .anyExchange().denyAll())
                .oauth2ResourceServer(oauth -> oauth.jwt(jwt -> jwt.jwtAuthenticationConverter(adapter)))
                .build();
    }
}
