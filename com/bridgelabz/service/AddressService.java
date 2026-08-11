package com.bridgelabz.service;

import com.bridgelabz.dao.AddressDAO;
import com.bridgelabz.dao.ContactDAO;
import com.bridgelabz.model.Address;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {

    @Autowired
    private AddressDAO addressDAO;

    @Autowired
    private ContactDAO contactDAO;


    // UC-07
    public int addAddress(Address address) {

        // First check whether contact exists
        ContactDAO contactDAOCheck = contactDAO;

        contactDAOCheck.getContact(
                address.getContactId()
        );

        return addressDAO.save(address);
    }


    // UC-08
    public List<Address> getAddresses(int contactId) {

        // Check contact exists
        contactDAO.getContact(contactId);

        return addressDAO.findByContactId(contactId);
    }


    // UC-09
    public int updateAddress(Address address) {

        return addressDAO.update(address);
    }


    // UC-10
    public int deleteAddress(int addressId) {

        return addressDAO.delete(addressId);
    }
}