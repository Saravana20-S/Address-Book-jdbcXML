package com.bridgelabz.controller;

import com.bridgelabz.model.Contact;
import com.bridgelabz.model.ContactDetails;
import com.bridgelabz.service.ContactService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    private ContactService contactService;


    // UC-01
    // Add Contact
    @PostMapping
    public int addContact(@RequestBody Contact contact) {

        return contactService.addContact(contact);
    }





    // UC-03
    // Get All Contacts
    @GetMapping
    public List<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }


    // UC-04
    // Update Contact
    @PutMapping("/{id}")
    public int updateContact(@PathVariable("id") int id, @RequestBody Contact contact) {
        return contactService.updateContact(id, contact);
    }


    // UC-05
    // Delete Contact
    @DeleteMapping("/{id}")
    public int deleteContact(@PathVariable("id") int id) {
        return contactService.deleteContact(id);
    }


    // UC-06
    // Search Contact
    @GetMapping("/search")
    public List<Contact> searchContact(@RequestParam("name") String name) {
        return contactService.searchContact(name);
    }

    // UC-02
    // Get Contact
    @GetMapping("/{id}")
    public Contact getContact(@PathVariable("id") int id) {
        return contactService.getContact(id);
    }


    // UC-11
    // View Complete Contact Details
    @GetMapping("/{id}/details")
    public ContactDetails getContactDetails(@PathVariable("id") int id) {
        return contactService.getContactDetails(id);
    }
}