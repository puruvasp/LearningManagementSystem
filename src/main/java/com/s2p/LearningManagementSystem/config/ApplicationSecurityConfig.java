package com.s2p.LearningManagementSystem.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
public class ApplicationSecurityConfig
{
    final DataBaseProviderBeanConfiguration dataBaseProviderBeanConfiguration;

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception
    {
        http.authorizeHttpRequests(
                request->request.anyRequest().permitAll()
        );

        return http.build();
    }
}
