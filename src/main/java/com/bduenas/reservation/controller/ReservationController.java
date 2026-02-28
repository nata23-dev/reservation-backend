package com.bduenas.reservation.controller;

import com.bduenas.reservation.dto.CreateReservationRequest;
import com.bduenas.reservation.dto.ReservationResponse;
import com.bduenas.reservation.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for reservation operations.
 */
@RestController
@RequestMapping("/reservas")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /**
     * Lists all reservations.
     *
     * @return list of all reservations
     */
    @GetMapping
    public ResponseEntity<List<ReservationResponse>> listAll() {
        var reservations = reservationService.findAll();
        return ResponseEntity.ok(reservations);
    }

    /**
     * Creates a new reservation.
     *
     * @param request the reservation creation request
     * @return the created reservation
     */
    @PostMapping
    public ResponseEntity<ReservationResponse> create(@Valid @RequestBody CreateReservationRequest request) {
        var created = reservationService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Cancels a reservation by its id.
     *
     * @param id the reservation ID
     * @return the cancelled reservation
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ReservationResponse> cancel(@PathVariable Long id) {
        var cancelled = reservationService.cancel(id);
        return ResponseEntity.ok(cancelled);
    }
}
