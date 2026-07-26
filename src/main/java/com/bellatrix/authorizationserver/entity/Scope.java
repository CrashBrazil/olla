package com.bellatrix.authorizationserver.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
@Table(name = "scope")
public class Scope {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String scope;

    @ManyToOne
    private Client client;

    public static Scope from(String scope,Client client){
        Scope sp = new Scope();
        sp.setScope(scope);
        sp.setClient(client);
        return sp;
    }
}
