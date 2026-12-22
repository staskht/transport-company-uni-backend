package com.transport.transportcompany.common;

import com.transport.transportcompany.common.enums.ErrorType;

public record Error(String code,String message,ErrorType type) {

    public static Error notFound(String code, String message) {
        return new Error(code, message, ErrorType.NOT_FOUND);
    }

    public static Error validation(String code, String message) {
        return new Error(code, message, ErrorType.VALIDATION);
    }

    public static Error conflict(String code, String message) {
        return new Error(code, message, ErrorType.CONFLICT);
    }

    public static Error unauthorized(String code, String message) {
        return new Error(code, message, ErrorType.CONFLICT);
    }

    public static Error forbidden(String code, String message) {
        return new Error(code, message, ErrorType.CONFLICT);
    }



}
