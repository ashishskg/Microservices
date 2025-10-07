package com.myorg.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myorg.entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

}
