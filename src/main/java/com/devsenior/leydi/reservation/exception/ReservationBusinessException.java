package com.devsenior.leydi.reservation.exception;

/**
 * Exception thrown when a business rule is violated in the reservation system.
 */
public class ReservationBusinessException extends RuntimeException {

    public ReservationBusinessException(String message) {
        super(message);
    }

    public ReservationBusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
