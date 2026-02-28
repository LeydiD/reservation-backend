package com.devsenior.leydi.reservation.model.dto.response;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Response DTO containing reservation details.
 *
 * @param id the unique reservation identifier
 * @param customerName the customer name
 * @param date the date of the reservation
 * @param time the time of the reservation
 * @param service the reserved service
 * @param status the current reservation status
 */
public record ReservationResponse(
        Long id,
        String customerName,
        LocalDate date,
        LocalTime time,
        String service,
        String status
) {}
