package com.github.cobaltmonster.exceptions;

public class UserAlreadyExistsException extends ApiException {
    public UserAlreadyExistsException(String email) {
        super(409, "USER_ALREADY_EXISTS",
                "User with email '" + email + "' already exists.");
    }
}
