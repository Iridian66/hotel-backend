package com.tecnm.merida.hotel_backend.domain.service;

import com.tecnm.merida.hotel_backend.domain.Guest;
import com.tecnm.merida.hotel_backend.domain.repository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GuestService {

    @Autowired
    private GuestRepository guestRepository;

    public List<Guest> getAll() {
        return guestRepository.getAll();
    }

    public Optional<Guest> getGuest(String guestId) {
        return guestRepository.getGuest(guestId);
    }

    public Guest save(Guest guest) {
        return guestRepository.save(guest);
    }

    public Optional<Guest> update(String guestId, Guest guest) {
        return getGuest(guestId).map(existing -> {
            guest.setGuestId(guestId);
            return guestRepository.save(guest);
        });
    }

    public boolean delete(String guestId) {
        if (getGuest(guestId).isPresent()) {
            guestRepository.delete(guestId);
            return true;
        }
        return false;
    }
}
