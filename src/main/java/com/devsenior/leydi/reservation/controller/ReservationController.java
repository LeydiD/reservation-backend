package com.devsenior.leydi.reservation.controller;

import com.devsenior.leydi.reservation.model.dto.request.CreateReservationRequest;
import com.devsenior.leydi.reservation.model.dto.response.ReservationResponse;
import com.devsenior.leydi.reservation.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.util.List;

/**
 * REST controller for reservation operations.
 */
@CrossOrigin(origins = "http://localhost:4200")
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
     * @return list of all reservations with 200 OK
     */
    @GetMapping
    public ResponseEntity<List<ReservationResponse>> listAll() {
        List<ReservationResponse> reservations = reservationService.findAll();
        return ResponseEntity.ok(reservations);
    }

    /**
     * Creates a new reservation.
     *
     * @param request the reservation creation data
     * @return the created reservation with 201 Created
     */
    @PostMapping
    public ResponseEntity<ReservationResponse> create(@Valid @RequestBody CreateReservationRequest request) {
        ReservationResponse created = reservationService.create(request);
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        // return ResponseEntity.status(HttpStatus.CREATED).body(created);
        return ResponseEntity.created(location).body(created);
    }

    /**
     * Cancels a reservation by id.
     *
     * @param id the reservation id to cancel
     * @return the cancelled reservation with 200 OK
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ReservationResponse> cancel(@PathVariable Long id) {
        ReservationResponse cancelled = reservationService.cancel(id);
        return ResponseEntity.ok(cancelled);
    }
}
