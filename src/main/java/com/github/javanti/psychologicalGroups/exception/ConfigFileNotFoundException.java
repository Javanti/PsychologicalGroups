package com.github.javanti.psychologicalGroups.exception;

public class ConfigFileNotFoundException extends RuntimeException {
        public ConfigFileNotFoundException(String message) {
            super(message);
        }

        public ConfigFileNotFoundException(String message, Throwable cause) {
            super(message, cause);
        }
    }