package com.tecnm.merida.hotel_backend.persistence;

import com.tecnm.merida.hotel_backend.domain.Guest;
import com.tecnm.merida.hotel_backend.domain.repository.GuestRepository;
import com.tecnm.merida.hotel_backend.persistence.crud.HuespedCrudRepository;
import com.tecnm.merida.hotel_backend.persistence.entity.Huesped;
import com.tecnm.merida.hotel_backend.persistence.mapper.GuestMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class HuespedRepository implements GuestRepository {

    @Autowired
    private HuespedCrudRepository huespedCrudRepository;

    @Autowired
    private GuestMapper mapper;

    @Override
    public List<Guest> getAll() {
        List<Huesped> huespedes = (List<Huesped>) huespedCrudRepository.findAll();
        return mapper.toGuests(huespedes);
    }

    @Override
    public Optional<Guest> getGuest(String guestId) {
        return huespedCrudRepository.findById(String.valueOf(guestId)).map(mapper::toGuest);
    }

    @Override
    public Guest save(Guest guest) {
        Huesped huesped = mapper.toHuesped(guest);
        return mapper.toGuest(huespedCrudRepository.save(huesped));
    }

    @Override
    public void delete(String guestId) {
        huespedCrudRepository.deleteById(String.valueOf(guestId));
    }
}
