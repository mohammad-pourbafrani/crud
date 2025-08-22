package com.crud.example.crud.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Define user accounts (in-memory for now)
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withUsername("mohammad")
                .password("{noop}12345") // {noop} means no password encoding
                .roles("USER")
                .build();

        UserDetails admin = User.withUsername("admin")
                .password("{noop}admin123")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    // Configure security rules
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) // disable CSRF for APIs
                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/public/**").permitAll() // public routes
                        .requestMatchers("/users/**").hasAnyRole("ADMIN" , "USER") // only ADMIN can access
                        .anyRequest().authenticated() // all others need login
                )
                .httpBasic(Customizer.withDefaults()) /* use basic authentication */
                .build();
    }
}
