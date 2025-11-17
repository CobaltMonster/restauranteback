package com.github.cobaltmonster.exceptions;

public class InvalidCredentialsException extends ApiException {
    public InvalidCredentialsException() {
        super(401, "INVALID_CREDENTIALS", "Email or password incorrect.");
    }
}
