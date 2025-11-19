package com.joao.transiction.service;

import com.joao.transiction.client.AuthClient;
import com.joao.transiction.client.AuthDTO;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class AuthService {
    private final AuthClient client;


    public AuthService(AuthClient client) {
        this.client = client;
    }

    public boolean validarAuth(){
        if (Objects.equals(client.validarAutorizacao().data().authorization(), "true")){
            return true;
        }
        return false;
    }
}
