package com.bduenas.reservation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Request body for creating a reservation.
 *
 * @param customerName the customer name
 * @param date         the reservation date
 * @param time         the reservation time
 * @param service      the service type
 */
public record CreateReservationRequest(
        @NotBlank @Size(max = 255) String customerName,
        @NotNull LocalDate date,
        @NotNull LocalTime time,
        @NotBlank @Size(max = 255) String service
) {}
