package com.zayed.management.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zayed.management.entities.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

}
