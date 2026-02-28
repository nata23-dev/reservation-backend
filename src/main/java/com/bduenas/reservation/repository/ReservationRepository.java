package com.bduenas.reservation.repository;

import com.bduenas.reservation.entity.Reservation;
import com.bduenas.reservation.entity.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Spring Data JPA repository for {@link Reservation}.
 */
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /**
     * Checks whether a reservation already exists for a given date and time.
     *
     * @param date the reservation date
     * @param time the reservation time
     * @return {@code true} if a reservation exists for the given date and time; otherwise {@code false}
     */
    boolean existsByDateAndTime(LocalDate date, LocalTime time);

    /**
     * Checks whether an active reservation exists for a given date and time.
     *
     * @param date   the reservation date
     * @param time   the reservation time
     * @param status the reservation status to filter by
     * @return {@code true} if a reservation exists for the given date, time and status; otherwise {@code false}
     */
    boolean existsByDateAndTimeAndStatus(LocalDate date, LocalTime time, ReservationStatus status);
}

