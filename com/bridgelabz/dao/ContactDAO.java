package com.bridgelabz.dao;

import com.bridgelabz.model.Contact;

import java.util.List;

public interface ContactDAO {

    // UC-01
    int addContact(Contact contact);

    // UC-02
    Contact getContact(int id);

    // UC-03
    List<Contact> getAllContacts();

    // UC-04
    int updateContact(int id, Contact contact);

    // UC-05
    int deleteContact(int id);

    // UC-06
    List<Contact> searchContact(String name);
}