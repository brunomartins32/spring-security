package com.example.demo.auth.infraestructure.security;

import com.example.demo.auth.domain.UserRole;
import com.example.demo.auth.infraestructure.persistence.entity.User;
import com.example.demo.auth.infraestructure.persistence.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {


    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, RestUserPasswordAuthenticatonFilter restUserPasswordAuthenticatonFilter) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .securityContext(context -> context.requireExplicitSave(false))
                .authorizeHttpRequests( auth -> auth
                        .requestMatchers("/api/auth/login").permitAll()
                        .anyRequest()
                        .authenticated())
                .addFilterAt(restUserPasswordAuthenticatonFilter, UsernamePasswordAuthenticationFilter.class);
 //                       .formLogin(Customizer.withDefaults());
        return http.build();
    };

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return  new BCryptPasswordEncoder();
    }


    @Bean
    CommandLineRunner initDatabase(UserRepository repository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (repository.count() == 0) {
                User usuario1 = new User();
                usuario1.setUsername("bmartins");
                usuario1.setPassword(passwordEncoder.encode("password"));
                usuario1.setRole(UserRole.ADMIN);


                User usuario2 = new User();
                usuario2.setUsername("martinsbruno");
                usuario2.setPassword(passwordEncoder.encode("password"));
                usuario2.setRole(UserRole.USER);


                repository.saveAll(List.of(usuario1, usuario2));
            }
        };
    }

}
