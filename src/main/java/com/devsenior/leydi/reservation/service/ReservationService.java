package com.devsenior.leydi.reservation.service;

import com.devsenior.leydi.reservation.entity.Reservation;
import com.devsenior.leydi.reservation.entity.ReservationStatus;
import com.devsenior.leydi.reservation.exception.ReservationBusinessException;
import com.devsenior.leydi.reservation.mapper.ReservationMapper;
import com.devsenior.leydi.reservation.model.dto.request.CreateReservationRequest;
import com.devsenior.leydi.reservation.model.dto.response.ReservationResponse;
import com.devsenior.leydi.reservation.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service containing the reservation business logic.
 * Works exclusively with DTOs; entity handling is delegated to the mapper.
 */
@Service
public class ReservationService {

    private static final String CONFLICT_MESSAGE = "A reservation already exists for the specified date and time";
    private static final String NOT_FOUND_MESSAGE = "Reservation not found with id: ";
    private static final String ALREADY_CANCELLED_MESSAGE = "Reservation is already cancelled";
    private static final String CANCELLED_STATUS = "CANCELLED";

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository, ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.reservationMapper = reservationMapper;
    }

    /**
     * Lists all reservations.
     *
     * @return list of all reservation responses
     */
    public List<ReservationResponse> findAll() {
        return reservationRepository.findAll().stream()
                .map(reservationMapper::toResponse)
                .toList();
    }

    /**
     * Creates a new reservation only if no other reservation exists for the same date and time.
     *
     * @param request the reservation creation data
     * @return the created reservation response with assigned id and ACTIVE status
     * @throws com.devsenior.leydi.reservation.exception.ReservationBusinessException if a reservation
     *         already exists for the same date and time
     */
    @Transactional
    public ReservationResponse create(CreateReservationRequest request) {
        if (reservationRepository.existsByDateAndTimeAndStatus(request.date(), request.time(), ReservationStatus.ACTIVE)) {
            throw new ReservationBusinessException(CONFLICT_MESSAGE);
        }
        Reservation entity = reservationMapper.toEntity(request);
        Reservation saved = reservationRepository.save(entity);
        return reservationMapper.toResponse(saved);
    }

    /**
     * Cancels a reservation by its id.
     *
     * @param id the reservation id to cancel
     * @return the cancelled reservation response
     * @throws com.devsenior.leydi.reservation.exception.ReservationBusinessException if the reservation
     *         is not found or is already cancelled
     */
    @Transactional
    public ReservationResponse cancel(Long id) {
        Reservation entity = reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationBusinessException(NOT_FOUND_MESSAGE + id));
        ReservationResponse dto = reservationMapper.toResponse(entity);
        if (CANCELLED_STATUS.equals(dto.status())) {
            throw new ReservationBusinessException(ALREADY_CANCELLED_MESSAGE);
        }
        reservationMapper.applyCancel(entity);
        Reservation saved = reservationRepository.save(entity);
        return reservationMapper.toResponse(saved);
    }
}
