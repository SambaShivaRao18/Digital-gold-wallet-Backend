package com.dgw.backend.repository;

import com.dgw.backend.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Integer> {

    Optional<Address> findFirstByStreetIgnoreCaseAndCityIgnoreCaseAndStateIgnoreCaseAndPostalCodeIgnoreCaseAndCountryIgnoreCase(
            String street,
            String city,
            String state,
            String postalCode,
            String country
    );

    Optional<Address> findFirstByStreetIgnoreCaseAndCityIgnoreCaseAndStateIgnoreCaseAndPostalCodeIsNullAndCountryIgnoreCase(
            String street,
            String city,
            String state,
            String country
    );
}