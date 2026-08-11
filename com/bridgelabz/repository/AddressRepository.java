package com.bridgelabz.repository;

import com.bridgelabz.dao.AddressDAO;
import com.bridgelabz.mapper.AddressRowMapper;
import com.bridgelabz.model.Address;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AddressRepository implements AddressDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    // UC-07
    @Override
    public int save(Address address) {

        String INSERT_QUERY = "INSERT INTO addresses (contact_id, street, city, state, pincode) VALUES (?, ?, ?, ?, ?) ";

        return jdbcTemplate.update(
                INSERT_QUERY,
                address.getContactId(),
                address.getStreet(),
                address.getCity(),
                address.getState(),
                address.getPincode()
        );
    }


    // UC-08
    @Override
    public List<Address> findByContactId(int contactId) {

        String SELECT_QUERY = "SELECT * FROM addresses WHERE contact_id = ? ORDER BY address_id ";

        return jdbcTemplate.query(
                SELECT_QUERY,
                new AddressRowMapper(),
                contactId
        );
    }


    // UC-09
    @Override
    public int update(Address address) {

        String UPDATE_QUERY = " UPDATE addresses SET street = ?, city = ?,state = ?, pincode = ? WHERE address_id = ? ";

        return jdbcTemplate.update(
                UPDATE_QUERY,
                address.getStreet(),
                address.getCity(),
                address.getState(),
                address.getPincode(),
                address.getAddressId()
        );
    }


    // UC-10
    @Override
    public int delete(int addressId) {

        String DELETE_QUERY = "DELETE FROM addresses WHERE address_id = ? ";

        return jdbcTemplate.update(
                DELETE_QUERY,
                addressId
        );
    }
}