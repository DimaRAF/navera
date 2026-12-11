package com.navera.navera_backend.shared;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CustomResonseException extends RuntimeException {
    private int code;//404 or200
    private String message;


    public static CustomResonseException ResourseNotFound(String message) {
        return new CustomResonseException(404, message);
    }

    public static CustomResonseException BadRequest(String message) {

        return new CustomResonseException(400, message);
    }

    public static CustomResonseException BadCredentials() {

        return new CustomResonseException(401, "Bad Credentials");
    }
}
