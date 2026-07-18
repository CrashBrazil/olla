package com.bellatrix.resourceserver.entity;

import com.bellatrix.resourceserver.entity.enuns.Role;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Message {

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID idMessage;

    @Nonnull
    private Role role;

    @Nonnull
    @Column(length = 25, unique = true)
    private String Content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUser", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idConversation", nullable = false)
    private Conversation conversation;



}
