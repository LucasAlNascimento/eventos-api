package com.aprendizado.api.services;

import com.aprendizado.api.domain.address.Address;
import com.aprendizado.api.domain.event.Event;
import com.aprendizado.api.domain.event.EventRequestDTO;
import com.aprendizado.api.repositories.AddressRepository;
import com.aprendizado.api.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private EventRepository eventRepository;

    public Address createAddress(EventRequestDTO data, Event event) {

        Address address = new Address();

        address.setCity(data.city());
        address.setUf(data.state());
        address.setEvent(event);

        return addressRepository.save(address);
    }
}
