package io.github.cursodsousa.eurekaserver;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Nova sintaxe Lambda para desabilitar o CSRF
                .csrf(csrf -> csrf.disable())

                // Substitui o authorizeRequests() por authorizeHttpRequests()
                .authorizeHttpRequests(authorize -> authorize
                        .anyRequest().authenticated())

                // Ativa o HTTP Basic usando o Customizer padrão do Spring Security 6
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}