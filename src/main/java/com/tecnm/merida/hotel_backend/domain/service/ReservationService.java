
package com.tecnm.merida.hotel_backend.domain.service;

import com.tecnm.merida.hotel_backend.domain.Reservation;
import com.tecnm.merida.hotel_backend.domain.ReservationItem;
import com.tecnm.merida.hotel_backend.persistence.ReservacionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ReservationService {

    @Autowired
    private ReservacionRepository reservacionRepository;

    @Transactional(readOnly = true)
    public List<Reservation> getAll() {
        return reservacionRepository.getAll();
    }

    @Transactional(readOnly = true)
    public Optional<List<Reservation>> getByGuest(String guestId) {

        if (guestId == null || guestId.isBlank()) {
            throw new IllegalArgumentException(
                    "Guest ID is required"
            );
        }

        return reservacionRepository.getByGuest(guestId);
    }

    @Transactional
    public Reservation save(Reservation reservation) {

        validateReservation(reservation);

        return reservacionRepository.save(reservation);
    }
    @Transactional
    public Optional<Reservation> update(
            int id,
            Reservation reservation
    ) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Reservation ID must be greater than zero"
            );
        }

        validateReservation(reservation);

        return reservacionRepository.update(id, reservation);
    }

    @Transactional
    public boolean delete(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Reservation ID must be greater than zero"
            );
        }

        return reservacionRepository.delete(id);
    }



    private void validateReservation(Reservation reservation) {

        if (reservation == null) {
            throw new IllegalArgumentException(
                    "Reservation information is required"
            );
        }

        if (reservation.getGuestId() == null
                || reservation.getGuestId().isBlank()) {
            throw new IllegalArgumentException(
                    "Guest ID is required"
            );
        }

        if (reservation.getDate() == null) {
            throw new IllegalArgumentException(
                    "Reservation date is required"
            );
        }

        if (reservation.getPaymentMethod() == null
                || reservation.getPaymentMethod().isBlank()) {
            throw new IllegalArgumentException(
                    "Payment method is required"
            );
        }

        if (reservation.getItems() == null
                || reservation.getItems().isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one room is required"
            );
        }

        Set<Integer> roomIds = new HashSet<>();

        for (ReservationItem item : reservation.getItems()) {

            if (item == null) {
                throw new IllegalArgumentException(
                        "Reservation item cannot be null"
                );
            }

            if (item.getRoomId() <= 0) {
                throw new IllegalArgumentException(
                        "Room ID must be greater than zero"
                );
            }

            if (!roomIds.add(item.getRoomId())) {
                throw new IllegalArgumentException(
                        "A room cannot be repeated in the same reservation"
                );
            }

            if (item.getNights() <= 0) {
                throw new IllegalArgumentException(
                        "Number of nights must be greater than zero"
                );
            }

            if (item.getTotal() < 0) {
                throw new IllegalArgumentException(
                        "Reservation total cannot be negative"
                );
            }
        }
    }
}
