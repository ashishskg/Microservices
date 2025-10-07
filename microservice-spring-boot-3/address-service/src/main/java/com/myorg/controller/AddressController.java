package com.myorg.controller;

import com.myorg.request.CreateAddressRequest;
import com.myorg.response.AddressResponse;
import com.myorg.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
// RefreshScope is for Config Server, if the property is updated after the address microservice started
// then read old value. Refreshcope takes updated value for "address.test"
@RefreshScope
public class AddressController {

    @Autowired
    private AddressService addressService;

    @Value("${address.test}")
    private String test;

    @PostMapping("/create")
    public AddressResponse createAddress(@RequestBody CreateAddressRequest createAddressRequest)    {
        return addressService.createAddress(createAddressRequest);
    }

    @GetMapping("/getById/{id}")
    public AddressResponse getById(@PathVariable long id)   {
        return addressService.getById(id);
    }

    @GetMapping("/test")
    public String getById()   {
        return test;
    }
}
