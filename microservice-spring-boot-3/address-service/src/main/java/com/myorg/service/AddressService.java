package com.myorg.service;

import com.myorg.entity.Address;
import com.myorg.repository.AddressRepository;
import com.myorg.request.CreateAddressRequest;
import com.myorg.response.AddressResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    public AddressResponse createAddress(CreateAddressRequest createAddressRequest) {
        Address address = new Address();
        address.setStreet(createAddressRequest.getStreet());
        address.setCity(createAddressRequest.getCity());

        addressRepository.save(address);

        return new AddressResponse(address);
    }

    public AddressResponse getById(long id) {
        log.info("Inside getById : " + id);
        Address address = addressRepository.getReferenceById(id);
        return new AddressResponse(address);
    }
}
