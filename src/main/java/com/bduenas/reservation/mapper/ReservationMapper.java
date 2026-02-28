package com.bduenas.reservation.mapper;

import com.bduenas.reservation.dto.CreateReservationRequest;
import com.bduenas.reservation.dto.ReservationResponse;
import com.bduenas.reservation.entity.Reservation;
import com.bduenas.reservation.entity.ReservationStatus;
import org.springframework.stereotype.Component;

/**
 * Mapper for converting between {@link Reservation} entities and reservation DTOs.
 */
@Component
public class ReservationMapper {

    /**
     * Converts a reservation entity to a response DTO.
     *
     * @param reservation the reservation entity
     * @return the corresponding response DTO
     */
    public ReservationResponse toResponse(Reservation reservation) {
        return new ReservationResponse(
                reservation.getId(),
                reservation.getCustomerName(),
                reservation.getDate(),
                reservation.getTime(),
                reservation.getService(),
                reservation.getStatus()
        );
    }

    /**
     * Converts a create request DTO to a new reservation entity (without id).
     *
     * @param request the creation request
     * @return a new reservation entity with status ACTIVE
     */
    public Reservation toEntity(CreateReservationRequest request) {
        return Reservation.builder()
                .customerName(request.customerName())
                .date(request.date())
                .time(request.time())
                .service(request.service())
                .status(ReservationStatus.ACTIVE)
                .build();
    }
}
