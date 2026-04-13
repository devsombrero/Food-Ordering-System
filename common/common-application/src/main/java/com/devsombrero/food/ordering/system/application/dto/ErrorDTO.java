package com.devsombrero.food.ordering.system.application.dto;

import lombok.Getter;

@Getter
public class ErrorDTO {

    private final String code;
    private final String message;

    public ErrorDTO(String code, String message) {
        this.code = code;
        this.message = message;
    }

    private ErrorDTO(Builder builder) {
        code = builder.code;
        message = builder.message;
    }

    public static final class Builder {
        private String code;
        private String message;

        private Builder() {
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder code(String val) {
            code = val;
            return this;
        }

        public Builder message(String val) {
            message = val;
            return this;
        }

        public ErrorDTO build() {
            return new ErrorDTO(this);
        }

    }
}
