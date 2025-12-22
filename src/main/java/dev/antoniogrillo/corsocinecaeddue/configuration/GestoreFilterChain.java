package dev.antoniogrillo.corsocinecaeddue.configuration;

import dev.antoniogrillo.corsocinecaeddue.filter.JwtFilter;
import dev.antoniogrillo.corsocinecaeddue.model.Ruolo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class GestoreFilterChain {

    private final JwtFilter filter;
    private final AuthenticationProvider provider;

    public GestoreFilterChain(JwtFilter filter, AuthenticationProvider provider) {
        this.filter = filter;
        this.provider = provider;
    }

    @Bean
    protected SecurityFilterChain getChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .cors(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(a->
                        a.requestMatchers("/all/**").permitAll()
                                .requestMatchers("/authorized/**").authenticated()
                                .requestMatchers("/admin/**").hasRole(Ruolo.ADMIN.name())
                                .requestMatchers("/user/**").hasAnyRole(Ruolo.UTENTE.name())
                                .anyRequest().authenticated()
                )
                .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
                .authenticationProvider(provider);
        return http.build();
    }
}
