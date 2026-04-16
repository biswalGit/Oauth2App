package com.pit.oauth2.app.security.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.oauth2.client.CommonOAuth2Provider;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
import org.springframework.security.web.SecurityFilterChain;

@Slf4j
@Configuration
public class Oauth2SecurityConfig {


   /* private ClientRegistration gitHubClientRegistration() {
        return CommonOAuth2Provider
                .GITHUB.getBuilder("github")
                .clientId("Ov23liGtI0LwRZmVGl4O")
                .clientSecret("a686fbb7bdd59845bfad0aabb92973935433b371")
                .build();
    }

    private ClientRegistration facebookClientRegistration() {
        return CommonOAuth2Provider
                .FACEBOOK.getBuilder("facebook")
                .clientId("1715469899621565")
                .clientSecret("b79108ae0da5fd45775c9a60ebd1e28b")
                .build();
    }

    @Bean
    public ClientRegistrationRepository clientRegistrationRepository() {
        ClientRegistration github = gitHubClientRegistration();
        ClientRegistration facebook = facebookClientRegistration();
        return new InMemoryClientRegistrationRepository(github,facebook);
    }
*/
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/secure").authenticated()
                        .anyRequest()
                        .permitAll()
                )
                .formLogin(Customizer.withDefaults())
                .oauth2Login(Customizer.withDefaults());

        return http.build();
    }
}
