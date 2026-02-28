package com.bduenas.reservation.exception;

/**
 * Thrown when a reservation operation is attempted on a reservation in an invalid state
 * (e.g. cancelling an already cancelled reservation).
 */
public class InvalidReservationStateException extends RuntimeException {

    public InvalidReservationStateException(String message) {
        super(message);
    }

    public InvalidReservationStateException(String message, Throwable cause) {
        super(message, cause);
    }
}
