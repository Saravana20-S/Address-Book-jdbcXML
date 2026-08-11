package com.bridgelabz.dao;

import com.bridgelabz.model.Address;

import java.util.List;

public interface AddressDAO {

    // UC-07
    int save(Address address);

    // UC-08
    List<Address> findByContactId(int contactId);

    // UC-09
    int update(Address address);

    // UC-10
    int delete(int addressId);
}