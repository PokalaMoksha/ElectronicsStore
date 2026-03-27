package com.lcdw.electronic.store.electronicstore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

    @Configuration
    @EnableMethodSecurity
    public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

            http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth

                            .requestMatchers(HttpMethod.POST, "/users").permitAll()
                            .requestMatchers("/users/image/**").permitAll()
                            .requestMatchers("/categories/**").permitAll()


                            // ✅ allow all logged-in users
                            .requestMatchers("/users/**").authenticated()
                              // create product
                            .requestMatchers("/products/**").authenticated()

                            .anyRequest().authenticated()
                    )

                    .httpBasic(Customizer.withDefaults());

            return http.build();
        }
    }