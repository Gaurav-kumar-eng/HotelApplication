
package com.example.hotelService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.example.dto.JwtRequest;
import com.example.dto.JwtResponse;
import com.example.jwt.JwtAuthenticationHelper;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private JwtAuthenticationHelper jwtHelper;

    @Autowired
    private UserDetailsService userDetailsService;

    public JwtResponse login(JwtRequest jwtRequest) {

        // Step 1: Authenticate user
        doAuthenticate(
            jwtRequest.getUsername(),
            jwtRequest.getPassword()
        );

        // Step 2: Get user details
        UserDetails userDetails =
            userDetailsService.loadUserByUsername(
                jwtRequest.getUsername()
            );

        // Step 3: Generate JWT token
        String token = jwtHelper.generateToken(userDetails);

        // Step 4: Return JWT response
        return JwtResponse.builder()
                .jwtToken(token)
                .build();
    }

    private void doAuthenticate(String username, String password) {

        UsernamePasswordAuthenticationToken authenticationToken =
            new UsernamePasswordAuthenticationToken(
                username,
                password
            );

        try {

            manager.authenticate(authenticationToken);

        } catch (BadCredentialsException e) {

            throw new BadCredentialsException(
                "Invalid Username or Password"
            );
        }
    }
}
