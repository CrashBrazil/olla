package com.bellatrix.resourceserver.entity.dto;

import com.bellatrix.resourceserver.entity.Message;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID idUser;

    @Nonnull
    private String username;

    @Nonnull
    @Column(length = 25, unique = true)
    private String email;

    @Nonnull
    @Column(length = 25, unique = true)
    private String password;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Message> messages = new ArrayList<>();
}
