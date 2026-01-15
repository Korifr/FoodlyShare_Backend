package fr.foodlyshare.foodlyshare.exception;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

/**
 * The type Error response.
 */
public class ErrorResponse {
    private final HttpStatus status;
    private final String code;
    private final String message;
    private final LocalDateTime timestamp;

    /**
     * Instantiates a new Error response.
     *
     * @param status    the status
     * @param code      the code
     * @param message   the message
     * @param timestamp the timestamp
     */
    public ErrorResponse(HttpStatus status, String code, String message, LocalDateTime timestamp) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
    }

    /**
     * Gets status.
     *
     * @return the status
     */
    public HttpStatus getStatus() {
        return status;
    }

    /**
     * Gets code.
     *
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets message.
     *
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Gets timestamp.
     *
     * @return the timestamp
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
