package com.bellatrix.authorizationserver.entity;

import com.bellatrix.resourceserver.entity.User;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.ComponentScan;

import java.util.UUID;

@Entity
@Data
@Table(name = "authority")
public class Authority {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;
    private String name;

    @ManyToOne
    private User user;

}
