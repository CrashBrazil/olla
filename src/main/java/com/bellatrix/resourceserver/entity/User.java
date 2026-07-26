package com.bellatrix.resourceserver.entity;

import com.bellatrix.authorizationserver.entity.Authority;
import com.bellatrix.resourceserver.entity.enuns.Role;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class User{

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID idUser;

    @Nonnull
    @Column(length = 100)
    private String username;

    @Nonnull
    @Column(length = 100, unique = true)
    private String email;

    @Nonnull
    @Column(length = 255, unique = true)
    private String password;

    @Nonnull
    private Role role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Message> messages = new ArrayList<>();

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Authority> authorities = new ArrayList<>();


}
