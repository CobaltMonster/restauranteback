package com.github.cobaltmonster.entity;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Entity
@Table(name = "users")
@Getter
@Setter
public class User extends PanacheEntity {

    private String name;

    @Column(unique = true)
    private String email;

    private String passwordHash;

    private String telephone;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> roles;
}
