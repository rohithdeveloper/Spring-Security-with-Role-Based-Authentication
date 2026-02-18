package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService UseruserDetailsService(PasswordEncoder encoder) {
        User.UserBuilder users = User.builder();
        UserDetails admin = users.username("rohith")
                .password(encoder.encode("password"))
                .roles("ADMIN")
                .build();
        UserDetails user = users.username("bunny")
                .password(encoder.encode("password"))
                .roles("USER")
                .build();

        System.out.println("Created users: " + admin + ", " + user);

        return new InMemoryUserDetailsManager(admin, user);
    }



    @SuppressWarnings("deprecation")
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(new AntPathRequestMatcher("/api/addtickets")).permitAll()
                        .requestMatchers(new AntPathRequestMatcher("/api/tickets/**")).authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .build();
    }

		
}

