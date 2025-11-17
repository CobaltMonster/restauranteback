package com.github.cobaltmonster.repositories;

import com.github.cobaltmonster.entity.User;
import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Objects;

@ApplicationScoped
public class UserRepository implements PanacheRepository<User> {

    public Uni<User> register(User user) {
        return persist(user);
    }

    public Uni<User> findByEmail(String email) {
        return find("email", email).firstResult();
    }

    public Uni<Boolean> existsByEmail(String email) {
        return find("email", email).firstResult()
                .map(Objects::nonNull);
    }

    public Uni<Boolean> existsByTelephone(String email) {
        return find("telephone", email).firstResult()
                .map(Objects::nonNull);
    }

}
