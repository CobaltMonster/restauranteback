package com.github.cobaltmonster.exceptions;

import lombok.Getter;

@Getter
public abstract class ApiException extends RuntimeException {
    private final int status;
    private final String code;

    public ApiException(int status, String code, String message) {
        super(message);
        this.status = status;
        this.code = code;
    }

}
