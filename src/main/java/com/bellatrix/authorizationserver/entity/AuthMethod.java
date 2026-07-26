package com.bellatrix.authorizationserver.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;

import java.util.UUID;

@Entity
@Data
@Table(name = "authmethod")
public class AuthMethod {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String authMethod;

    @ManyToOne
    private Client client;

    public static AuthMethod from (ClientAuthenticationMethod clientAuthenticationMethod, Client client){
        AuthMethod am = new AuthMethod();
        am.setAuthMethod(clientAuthenticationMethod.getValue());
        am.setClient(client);

        return am;
    }

}
