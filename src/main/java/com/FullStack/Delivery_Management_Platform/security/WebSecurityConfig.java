package com.FullStack.Delivery_Management_Platform.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class WebSecurityConfig
{

    private final JwtAuthFilter jwtAuthFilter;

    private final OAuth2SuccessHandler oAuth2SuccessHandler;

    // Inject DaoAuthenticationProvider from AppConfig
    private final DaoAuthenticationProvider authenticationProvider;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
    {

        http

                // Register Authentication Provider
                .authenticationProvider(authenticationProvider)

                // Disable CSRF for REST APIs
                .csrf(csrf -> csrf.disable())

                .cors(cors -> {})

                // Stateless session because JWT is used
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // Authorization Rules
                .authorizeHttpRequests(auth -> auth

                        // Public APIs
                        .requestMatchers(
                                "/auth/**",
                                "/oauth2/**",
                                "/login/**",
                                "/error"
                        ).permitAll()

                        // Public GET APIs
                        .requestMatchers(HttpMethod.GET,
                                "/products/**",
                                "/shops/**"
                        ).permitAll()

                        // User APIs
                        .requestMatchers("/users/**")
                        .hasAnyRole("SUPER_ADMIN", "CUSTOMER", "SHOP_MANAGER")

                        // Shop Manager APIs
                        .requestMatchers("/shops/manage/**")
                        .hasRole("SHOP_MANAGER")

                        // Product Management
                        .requestMatchers("/products/manage/**")
                        .hasRole("SHOP_MANAGER")

                        // Orders
                        .requestMatchers("/orders/**")
                        .authenticated()

                        // Payments
                        .requestMatchers("/payments/**")
                        .authenticated()

                        // Admin APIs
                        .requestMatchers("/admin/**")
                        .hasRole("SUPER_ADMIN")

                        // Everything else
                        .anyRequest()
                        .authenticated()

                )

                // OAuth2 Login
                .oauth2Login(oauth ->
                        oauth.successHandler(oAuth2SuccessHandler)
                );

        // JWT Filter
        http.addFilterBefore(
                jwtAuthFilter,
                UsernamePasswordAuthenticationFilter.class
        );

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception
    {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of("http://localhost:5173"));
        configuration.setAllowedMethods(List.of(
                "GET",
                "POST",
                "PUT",
                "DELETE",
                "OPTIONS"
        ));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

}
