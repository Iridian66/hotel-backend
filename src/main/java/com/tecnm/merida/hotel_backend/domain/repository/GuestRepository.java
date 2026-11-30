package com.tecnm.merida.hotel_backend.domain.repository;

import com.tecnm.merida.hotel_backend.domain.Guest;
import java.util.List;
import java.util.Optional;

public interface GuestRepository {
    List<Guest> getAll();
    Optional<Guest> getGuest(String guestId);
    Guest save(Guest guest);
    void delete(String guestId);
}
