package com.example.SpringBootConceptsPractice.SpringSecurity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class AuthConfig {

    @Autowired
    DataSource dataSource;

    @Bean
    UserDetailsService userDetailsService() {
        List<UserDetails> userDetails = new ArrayList<>();
        userDetails.add(
                User.withUsername("vivek")
                        .password("password")
                        .authorities("read")
                        .build()
        );
        userDetails.add(
                User.withUsername("rahul")
                        .password("password")
                        .authorities("read", "write")
                        .build()
        );
        JdbcUserDetailsManager userDetailsManager = new JdbcUserDetailsManager(dataSource);
        //userDetailsManager.createUser(userDetails.get(0));
        //userDetailsManager.createUser(userDetails.get(1));
        return userDetailsManager;

    }
    @Bean
    PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, CustomAuthenticationProvider authProvider) throws Exception {
//        return http
//                .authorizeHttpRequests((authz) -> authz
//                        //.anyRequest().authenticated()
//                        .anyRequest().permitAll()
//                ).httpBasic(Customizer.withDefaults())
//                .authenticationProvider(authProvider).build();
//        return http
//                .authorizeHttpRequests((authz) -> authz
//                        //.anyRequest().authenticated()
//                        .anyRequest().hasAuthority("write")
//                ).httpBasic(Customizer.withDefaults())
//                .authenticationProvider(authProvider).build();
        return http
                .authorizeHttpRequests((authz) -> authz
                        //.anyRequest().authenticated()
                        .requestMatchers(HttpMethod.GET, "/inventory/get").hasAuthority("read")
                        .requestMatchers(HttpMethod.GET, "/inventory/put").permitAll()
                ).httpBasic(Customizer.withDefaults())
                .authenticationProvider(authProvider).build();

    }
}


