package com.bduenas.reservation.exception;

/**
 * Thrown when attempting to create a reservation for a date and time that already has one.
 */
public class DuplicateReservationException extends RuntimeException {

    public DuplicateReservationException(String message) {
        super(message);
    }

    public DuplicateReservationException(String message, Throwable cause) {
        super(message, cause);
    }
}
