package com.devsenior.leydi.reservation.mapper;

import com.devsenior.leydi.reservation.entity.Reservation;
import com.devsenior.leydi.reservation.entity.ReservationStatus;
import com.devsenior.leydi.reservation.model.dto.request.CreateReservationRequest;
import com.devsenior.leydi.reservation.model.dto.response.ReservationResponse;
import org.springframework.stereotype.Component;

/**
 * Mapper for converting between Reservation entity and DTOs.
 * Handles all entity creation and mutation; the service works only with DTOs.
 */
@Component
public class ReservationMapper {

    /**
     * Converts a create request to an entity (without id), with status ACTIVE.
     *
     * @param request the create request
     * @return a new Reservation entity ready to persist
     */
    public Reservation toEntity(CreateReservationRequest request) {
        Reservation reservation = new Reservation();
        reservation.setCustomerName(request.customerName());
        reservation.setDate(request.date());
        reservation.setTime(request.time());
        reservation.setService(request.service());
        reservation.setStatus(ReservationStatus.ACTIVE);
        return reservation;
    }

    /**
     * Converts an entity to a response DTO.
     *
     * @param entity the reservation entity
     * @return the response DTO
     */
    public ReservationResponse toResponse(Reservation entity) {
        return new ReservationResponse(
                entity.getId(),
                entity.getCustomerName(),
                entity.getDate(),
                entity.getTime(),
                entity.getService(),
                entity.getStatus().name()
        );
    }

    /**
     * Applies cancel status to an entity.
     *
     * @param entity the reservation entity to update
     */
    public void applyCancel(Reservation entity) {
        entity.setStatus(ReservationStatus.CANCELLED);
    }
}
