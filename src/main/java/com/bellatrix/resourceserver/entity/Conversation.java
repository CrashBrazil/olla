package com.bellatrix.resourceserver.entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Conversation {
    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private UUID idConversation;

    @Nonnull
    @Column(length = 30)
    private String title;

    @OneToMany(mappedBy = "conversation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Message> message = new ArrayList<>();


}
