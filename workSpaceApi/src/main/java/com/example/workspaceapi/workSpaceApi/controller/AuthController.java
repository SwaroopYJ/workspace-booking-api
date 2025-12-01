package com.example.workspaceapi.workSpaceApi.controller;


import com.example.workspaceapi.workSpaceApi.security.AuthRequest;
import com.example.workspaceapi.workSpaceApi.security.AuthResponse;
import com.example.workspaceapi.workSpaceApi.security.JwtUtility;
import com.example.workspaceapi.workSpaceApi.service.workspaceimpl.UserServiceimpl;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    @Autowired
    private JwtUtility jwtUtility;

    @Autowired
    private UserServiceimpl userServiceimpl;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/authenticate")
    public ResponseEntity<?> createToken(@RequestBody AuthRequest authRequest){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUserName(), authRequest.getPassword()));

        UserDetails userDetails = userServiceimpl.loadUserByUsername(authRequest.getUserName());
        String token = jwtUtility.generateToken(userDetails.getUsername());

        return ResponseEntity.ok(new AuthResponse(token));
    }

}
