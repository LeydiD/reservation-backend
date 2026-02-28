package com.devsenior.leydi.reservation.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Request DTO for creating a new reservation.
 *
 * @param customerName the name of the customer making the reservation
 * @param date the date of the reservation
 * @param time the time of the reservation
 * @param service the service to be reserved
 */
public record CreateReservationRequest(
        @NotBlank(message = "Customer name is required")
        @Size(max = 100)
        String customerName,

        @NotNull(message = "Reservation date is required")
        LocalDate date,

        @NotNull(message = "Reservation time is required")
        LocalTime time,

        @NotBlank(message = "Service is required")
        @Size(max = 100)
        String service
) {}
