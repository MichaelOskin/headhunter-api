package org.headhunter.api.exception;


/**
 * Exception thrown when an error occurs during API client operations.
 */
public class ApiClientException extends RuntimeException {
    public ApiClientException(String message, Throwable cause) {
        super(message, cause);
    }
}
