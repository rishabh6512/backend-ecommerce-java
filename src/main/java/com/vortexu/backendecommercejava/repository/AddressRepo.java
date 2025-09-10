package com.vortexu.backendecommercejava.repository;

import com.vortexu.backendecommercejava.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository<Address, Long> { }