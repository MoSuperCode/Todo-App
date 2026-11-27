package org.example.todo.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.*;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false)
    private String surname;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String username;

    @Column (unique = true,nullable = false)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    private String codeHash;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private Instant createdAt;

    private Date deletedAt;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GroupMembership> groupMemberships = new ArrayList<>();






}
