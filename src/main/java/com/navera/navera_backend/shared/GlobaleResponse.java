package com.navera.navera_backend.shared;

import lombok.Getter;

import java.util.List;

@Getter
public class GlobaleResponse<T> {
    public final static String SUCCESS = "success";
    public final static String ERROR = "error";

    private final String status;
    private final T data;
    private final List<ErrorItem> errors;

    public GlobaleResponse(List<ErrorItem> errors) {
        this.status = ERROR;
        this.data = null;
        this.errors = errors;

    }


    public GlobaleResponse(T data) {
        this.status = SUCCESS;
        this.data = data;
        this.errors = null;

    }

    public record ErrorItem(String message) {

    }


}


/*
 * {
 *      status:"success"
 *      data: [] | {}
 *      error: null
 *
 * }
 * {
 *      status:"error"
 *      data: null
 *      error: [{},{}]
 *
 * }
 *
 *
 *
 * */