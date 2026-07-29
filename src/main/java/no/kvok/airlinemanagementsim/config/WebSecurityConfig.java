package no.kvok.airlinemanagementsim.config;

import no.kvok.airlinemanagementsim.world.multiplayer.player.PlayerDetailsService;
import no.kvok.airlinemanagementsim.world.multiplayer.player.PlayerRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        return http.authorizeHttpRequests(
                request ->
                    request.
                            requestMatchers("/api/v1/**").authenticated()
                            .requestMatchers("/").permitAll()
                            .requestMatchers("/dash").authenticated()
                            .requestMatchers("/home").authenticated()
                            .requestMatchers("/login").permitAll()
                            .requestMatchers("/signupData").permitAll()
                            .requestMatchers("/signup").permitAll()
                            .requestMatchers("/css/**").permitAll()
                            .requestMatchers("/js/**").permitAll()
                            .requestMatchers("/favicon.ico").permitAll()
                )
                    .formLogin(form ->
                        form.loginPage("/login")
                            .loginProcessingUrl("/loginData")
                            .defaultSuccessUrl("/dash"))
                .build();
    }


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
