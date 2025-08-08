package com.github.javanti.psychologicalGroups.exception;

public class ConfigCreationException extends RuntimeException {
        public ConfigCreationException(String message) {
            super(message);
        }

        public ConfigCreationException(String message, Throwable cause) {
            super(message, cause);
        }
    }