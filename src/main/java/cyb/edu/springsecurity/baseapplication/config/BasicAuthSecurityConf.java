package cyb.edu.springsecurity.baseapplication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import cyb.edu.springsecurity.baseapplication.service.CustomUserDetailsService;

@Configuration
public class BasicAuthSecurityConf {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize

                        // Public APIs
                        .requestMatchers("/api/public/**").permitAll()

                        // Admin APIs → ROLE_ADMIN required
                        .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN")

                        // User APIs → ROLE_USER OR ROLE_ADMIN
                        .requestMatchers("/api/user/**")
                        .hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")

                        // बाकी सब authenticated
                        .anyRequest().authenticated())

                // Basic Authentication enable
                .httpBasic(Customizer.withDefaults())

                // Stateless (API use case)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}