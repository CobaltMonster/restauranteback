package com.github.cobaltmonster.controllers;

import com.github.cobaltmonster.entity.User;
import com.github.cobaltmonster.exceptions.UserAlreadyExistsException;
import com.github.cobaltmonster.repositories.UserRepository;
import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LoginController {

    @Inject
    UserRepository userRepository;

    @POST
    @Path("/login")
    @PermitAll
    public Uni<Response> login(User user) {
        return userRepository.existsByEmail(user.getEmail())
                .onItem().transform(exists -> {

                    if (exists) {
                        throw new UserAlreadyExistsException(user.getEmail());
                    }

                    return Response.ok().build();
                });
    }
}
