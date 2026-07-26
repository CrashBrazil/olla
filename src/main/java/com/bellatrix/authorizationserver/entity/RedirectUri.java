package com.bellatrix.authorizationserver.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
@Table(name = "redirecturi")
public class RedirectUri {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String redirectUri;

    @ManyToOne
    private Client client;

    public static RedirectUri from(String redirectUri, Client client){
        RedirectUri ru = new RedirectUri();

        ru.setRedirectUri(redirectUri);
        ru.setClient(client);
        return ru;
    }

}
