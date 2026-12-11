package com.practica.svc_auth.service;

import com.practica.svc_auth.dto.CredentialRequest;
import com.practica.svc_auth.repository.CredentialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {
    @Autowired
    private CredentialRepository credentialRepository;

    @Autowired
    private BCryptPasswordEncoder PasswordEncoder;
    @Autowired
    private PasswordEncoder passwordEncoder;

    //Metodo que contiene la logica de autentication

    public Map<String, String> login(CredentialRequest dto){
        return credentialRepository.findByUsername(dto.getUsername())
                .filter(c->passwordEncoder.matches(dto.getPassword(), c.getPassword()))
                .map(c-> Map.of(
                        "token", "jwt-simulado" + System.currentTimeMillis(),
                        "mensaje", "Coneccion exitosa"
                        ))
                .orElse(Map.of("error", "Credenciales Incorrectas"));

    }

}
