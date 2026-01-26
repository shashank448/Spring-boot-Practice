package com.example.SpringBootConceptsPractice.SpringSecurity;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {
    @Autowired
    UserDetailsService userDetailsService;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        System.out.println("Inside Authenticate method of CustomAuthenticationProvider");
        String userName = authentication.getName();
        String password = null;
        UserDetails userDetails = null;
        try{
            userDetails = userDetailsService.loadUserByUsername(userName);
            password = String.valueOf(authentication.getCredentials());
            if(!passwordEncoder.matches(password, userDetails.getPassword())){ // Checking the received password with the stored password at server side
                throw new AuthenticationCredentialsNotFoundException("Invalid Password");
            }
        }catch (Exception e){
            throw e;
        }

        return new UsernamePasswordAuthenticationToken(userDetails, password, userDetails.getAuthorities());
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
