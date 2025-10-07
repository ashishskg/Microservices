package com.myorg.service;

import com.myorg.feignclients.AddressFeignClient;
import com.myorg.response.AddressResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CommonService {

    @Autowired
    AddressFeignClient addressFeignClient;

    long count = 1;

    @CircuitBreaker(name = "addressService", fallbackMethod = "fallbackGetAddressById")
    public AddressResponse getAddressById(long addressId)   {
        log.info("count : " + count++);
        AddressResponse addressResponse = addressFeignClient.getById(addressId);
        return addressResponse;

//        Mono<AddressResponse> addressResponseMono = webClient.get().uri("/getById/" + addressId).retrieve().bodyToMono(AddressResponse.class);
//        return addressResponseMono.block();
    }

    public AddressResponse fallbackGetAddressById(long addressId, Throwable th) {
        log.error("Error : " + th);
        return new AddressResponse();
    }
}
