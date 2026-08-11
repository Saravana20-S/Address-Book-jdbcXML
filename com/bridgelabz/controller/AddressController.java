package com.bridgelabz.controller;

import com.bridgelabz.model.Address;
import com.bridgelabz.service.AddressService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class AddressController {

    @Autowired
    private AddressService addressService;


    // UC-07
    // Add Address
    @PostMapping("/{contactId}/address")
    public int addAddress(@PathVariable("contactId") int contactId, @RequestBody Address address) {
        address.setContactId(contactId);
        return addressService.addAddress(address);
    }


    // UC-08
    // Get Addresses
    @GetMapping("/{contactId}/address")
    public List<Address> getAddresses(@PathVariable("contactId") int contactId) {
        return addressService.getAddresses(contactId);
    }


    // UC-09
    // Update Address
    @PutMapping("/{contactId}/address/{addressId}")
    public int updateAddress(@PathVariable("contactId") int contactId, @PathVariable("addressId") int addressId,
            @RequestBody Address address) {

        address.setContactId(contactId);
        address.setAddressId(addressId);
        return addressService.updateAddress(address);
    }


    // UC-10
    // Delete Address
    @DeleteMapping("/{contactId}/address/{addressId}")
    public int deleteAddress(@PathVariable("contactId") int contactId,
            @PathVariable("addressId") int addressId) {
        return addressService.deleteAddress(addressId);
    }
}