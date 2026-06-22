package com.example.jdata_05_client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
public class SecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // мы должны авторизовывать любой запрос
                .authorizeRequests( authRequests ->
                        authRequests.anyRequest().authenticated()
                )
                // и для oauth2 логина использовать стандартную страничку oauth2LoginPage, которая используется oidc-клиентом
                .oauth2Login( oauth2Login ->
                        oauth2Login.loginPage("/oauth2/authorization/articles-client-oidc")
                )
                // и использовать дефолтные настройки oauth2-клиента
                .oauth2Client(withDefaults()); // какой из withDefaults?
        return http.build();
    }
}
