package com.bridgelabz.mapper;

import com.bridgelabz.model.Contact;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ContactRowMapper implements RowMapper<Contact> {

    @Override
    public Contact mapRow(ResultSet rs, int rowNum) throws SQLException {

        Contact contact = new Contact();

        contact.setContactId(rs.getInt("contact_id"));

        contact.setName(rs.getString("name"));

        contact.setPhone(rs.getString("phone"));

        contact.setEmail(rs.getString("email"));

        return contact;
    }
}