package com.bridgelabz.service;

import com.bridgelabz.dao.ContactDAO;
import com.bridgelabz.model.Contact;
import com.bridgelabz.model.ContactDetails;
import com.bridgelabz.model.Address;
import com.bridgelabz.dao.AddressDAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    @Autowired
    private ContactDAO contactDAO;

    @Autowired
    private AddressDAO addressDAO;


    // UC-01
    public int addContact(Contact contact) {

        if (contact.getName() == null ||
                contact.getName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Contact name is mandatory"
            );
        }

        if (contact.getPhone() == null ||
                contact.getPhone().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Phone number is mandatory"
            );
        }

        return contactDAO.addContact(contact);
    }


    // UC-02
    public Contact getContact(int id) {

        return contactDAO.getContact(id);
    }


    // UC-03
    public List<Contact> getAllContacts() {

        return contactDAO.getAllContacts();
    }


    // UC-04
    public int updateContact(int id, Contact contact) {

        if (contact.getName() == null ||
                contact.getName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Contact name is mandatory"
            );
        }

        if (contact.getPhone() == null ||
                contact.getPhone().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Phone number is mandatory"
            );
        }

        return contactDAO.updateContact(id, contact);
    }


    // UC-05
    public int deleteContact(int id) {

        return contactDAO.deleteContact(id);
    }


    // UC-06
    public List<Contact> searchContact(String name) {

        return contactDAO.searchContact(name);
    }


    // UC-11
    public ContactDetails getContactDetails(int contactId) {

        Contact contact = contactDAO.getContact(contactId);

        List<Address> addresses =
                addressDAO.findByContactId(contactId);

        ContactDetails contactDetails =
                new ContactDetails();

        contactDetails.setContact(contact);
        contactDetails.setAddresses(addresses);

        return contactDetails;
    }
}