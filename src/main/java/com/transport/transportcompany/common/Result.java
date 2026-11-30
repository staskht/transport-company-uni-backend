package com.transport.transportcompany.common;

import java.util.Objects;

public final class Result<T> {

    private final T value;
    private final Error error;
    private final boolean success;

    private Result(T value, Error error, boolean success) {
        this.value = value;
        this.error = error;
        this.success = success;
    }

    public static <T> Result<T> success(T value) {
        return new Result<>(value, null, true);
    }

    public static Result<Void> success() {
        return new Result<>(null, null, true);
    }

    public static <T> Result<T> failure(Error error) {
        return new Result<>(
                null,
                Objects.requireNonNull(error),
                false
        );
    }

    public boolean isSuccess() {
        return success;
    }

    public boolean isFailure() {
        return !success;
    }

    public T getValue() {
        if (isFailure()) {
            throw new IllegalStateException(
                    "Cannot access the value of a failed result"
            );
        }

        return value;
    }

    public Error getError() {
        if (isSuccess()) {
            throw new IllegalStateException(
                    "Cannot access the error of a successful result"
            );
        }

        return error;
    }
}
