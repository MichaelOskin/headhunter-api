package org.headhunter.api.exception;


/**
 * Exception thrown when an error occurs during configuration loading or parsing.
 */
public class ConfigurationException extends RuntimeException {
    public ConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}
