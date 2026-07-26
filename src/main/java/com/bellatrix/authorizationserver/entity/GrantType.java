package com.bellatrix.authorizationserver.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.oauth2.core.AuthorizationGrantType;

import java.util.UUID;

@Entity
@Data
@Table(name = "granttype")
public class GrantType {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String grantType;

    @ManyToOne
    private Client client;

    public static GrantType from(AuthorizationGrantType grantType, Client client){
        GrantType gt = new GrantType();
        gt.setGrantType(gt.getGrantType());
        gt.setClient(client);
        return gt;
    }
}
