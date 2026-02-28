package com.bduenas.reservation.service;

import com.bduenas.reservation.dto.CreateReservationRequest;
import com.bduenas.reservation.dto.ReservationResponse;
import com.bduenas.reservation.entity.ReservationStatus;
import com.bduenas.reservation.exception.DuplicateReservationException;
import com.bduenas.reservation.exception.InvalidReservationStateException;
import com.bduenas.reservation.exception.ResourceNotFoundException;
import com.bduenas.reservation.mapper.ReservationMapper;
import com.bduenas.reservation.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service containing the business logic for reservations.
 */
@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository, ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.reservationMapper = reservationMapper;
    }

    /**
     * Returns all reservations.
     *
     * @return list of all reservations as response DTOs
     */
    public List<ReservationResponse> findAll() {
        return reservationRepository.findAll().stream()
                .map(reservationMapper::toResponse)
                .toList();
    }

    /**
     * Creates a reservation only if no other active reservation exists for the same date and time.
     *
     * @param request the creation request containing customer name, date, time and service
     * @return the created reservation as a response DTO
     * @throws DuplicateReservationException if an active reservation already exists for the given date and time
     */
    @Transactional
    public ReservationResponse create(CreateReservationRequest request) {
        if (reservationRepository.existsByDateAndTimeAndStatus(
                request.date(), request.time(), ReservationStatus.ACTIVE)) {
            throw new DuplicateReservationException(
                    "A reservation already exists for date %s and time %s".formatted(request.date(), request.time())
            );
        }
        var reservation = reservationMapper.toEntity(request);
        var saved = reservationRepository.save(reservation);
        return reservationMapper.toResponse(saved);
    }

    /**
     * Cancels a reservation by its unique identifier.
     *
     * @param id the reservation ID
     * @return the cancelled reservation as a response DTO
     * @throws ResourceNotFoundException       if no reservation exists with the given id
     * @throws InvalidReservationStateException if the reservation is already cancelled
     */
    @Transactional
    public ReservationResponse cancel(Long id) {
        var reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));
        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new InvalidReservationStateException("Reservation with id %d is already cancelled".formatted(id));
        }
        reservation.setStatus(ReservationStatus.CANCELLED);
        var saved = reservationRepository.save(reservation);
        return reservationMapper.toResponse(saved);
    }
}
