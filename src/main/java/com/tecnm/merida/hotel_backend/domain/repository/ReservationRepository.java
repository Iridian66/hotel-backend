package com.tecnm.merida.hotel_backend.domain.repository;

import com.tecnm.merida.hotel_backend.domain.Reservation;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository {
    List<Reservation> getAll();
    Optional<List<Reservation>> getByGuest(String guestId);
    Reservation save(Reservation reservation);
}
