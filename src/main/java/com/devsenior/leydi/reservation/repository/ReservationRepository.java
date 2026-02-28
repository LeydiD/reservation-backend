package com.devsenior.leydi.reservation.repository;

import com.devsenior.leydi.reservation.entity.Reservation;
import com.devsenior.leydi.reservation.entity.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Spring Data JPA repository for {@link Reservation}.
 */
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /**
     * Checks whether an active reservation already exists for the given date and time.
     *
     * @param date the reservation date to check
     * @param time the reservation time to check
     * @param status the reservation status (typically ACTIVE)
     * @return {@code true} if there is at least one reservation with the given date,
     *         time and status; otherwise {@code false}
     */
    boolean existsByDateAndTimeAndStatus(LocalDate date, LocalTime time, ReservationStatus status);
}
