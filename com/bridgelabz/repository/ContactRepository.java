package com.bridgelabz.repository;

import com.bridgelabz.dao.ContactDAO;
import com.bridgelabz.mapper.ContactRowMapper;
import com.bridgelabz.model.Contact;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ContactRepository implements ContactDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    // UC-01
    @Override
    public int addContact(Contact contact) {

        String INSERT_QUERY = " INSERT INTO contacts (name, phone, email) VALUES (?, ?, ?) ";

        return jdbcTemplate.update(
                INSERT_QUERY,
                contact.getName(),
                contact.getPhone(),
                contact.getEmail()
        );
    }


    // UC-02
    @Override
    public Contact getContact(int id) {

        String SELECT_QUERY = " SELECT * FROM contacts WHERE contact_id = ? ";

        return jdbcTemplate.queryForObject(
                SELECT_QUERY,
                new ContactRowMapper(),
                id
        );
    }


    // UC-03
    @Override
    public List<Contact> getAllContacts() {

        String SELECT_QUERY = "SELECT * FROM contacts ORDER BY contact_id";

        return jdbcTemplate.query(
                SELECT_QUERY,
                new ContactRowMapper()
        );
    }


    // UC-04
    @Override
    public int updateContact(int id, Contact contact) {

        String UPDATE_QUERY = " UPDATE contacts SET name = ?, phone = ?, email = ? WHERE contact_id = ? ";

        return jdbcTemplate.update(
                UPDATE_QUERY,
                contact.getName(),
                contact.getPhone(),
                contact.getEmail(),
                id
        );
    }


    // UC-05
    @Override
    public int deleteContact(int id) {

        String DELETE_QUERY = "  DELETE FROM contacts WHERE contact_id = ? ";

        return jdbcTemplate.update(
                DELETE_QUERY,
                id
        );
    }


    // UC-06
    @Override
    public List<Contact> searchContact(String name) {

        String SEARCH_QUERY = "SELECT *  FROM contacts WHERE name ILIKE ? ORDER BY contact_id";

        return jdbcTemplate.query(
                SEARCH_QUERY,
                new ContactRowMapper(),
                "%" + name + "%"
        );
    }
}