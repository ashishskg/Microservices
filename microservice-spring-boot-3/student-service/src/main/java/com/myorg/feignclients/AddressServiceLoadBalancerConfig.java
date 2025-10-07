package com.myorg.feignclients;

import feign.Feign;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.context.annotation.Bean;

/* NOTE:: If we're using the API Gateway then don't have to implement the Load Balancing.
* API Gateway takes care of that. Since Commented these code.
*/

//@LoadBalancerClient(value = "address-service")
//public class AddressServiceLoadBalancerConfig {
//
//    @LoadBalanced
//    @Bean
//    public Feign.Builder feignBuilder() {
//        return Feign.builder();
//    }
//}
