package com.bduenas.reservation.dto;

import com.bduenas.reservation.entity.ReservationStatus;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Response DTO for a reservation.
 *
 * @param id           the reservation ID
 * @param customerName the customer name
 * @param date         the reservation date
 * @param time         the reservation time
 * @param service      the service type
 * @param status       the reservation status
 */
public record ReservationResponse(
        Long id,
        String customerName,
        LocalDate date,
        LocalTime time,
        String service,
        ReservationStatus status
) {}
