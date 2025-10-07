package com.myorg.feignclients;

import com.myorg.response.AddressResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "${address.service.url}", value = "address-feign-client", path = "/api/address")
//@FeignClient(value = "address-service", path = "/api/address")

// Feign Client with API Gateway
@FeignClient(value = "api-gateway")
public interface AddressFeignClient {

    //    @GetMapping("/getById/{id}")


    @GetMapping("/address-service/api/address/getById/{id}")
    public AddressResponse getById(@PathVariable long id);
}
