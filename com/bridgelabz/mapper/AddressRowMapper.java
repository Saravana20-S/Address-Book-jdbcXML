package com.bridgelabz.mapper;

import com.bridgelabz.model.Address;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AddressRowMapper implements RowMapper<Address> {

    @Override
    public Address mapRow(ResultSet rs, int rowNum)
            throws SQLException {

        Address address = new Address();

        address.setAddressId(rs.getInt("address_id"));

        address.setContactId(rs.getInt("contact_id"));

        address.setStreet(rs.getString("street"));

        address.setCity(rs.getString("city"));

        address.setState(rs.getString("state"));

        address.setPincode(rs.getString("pincode"));

        return address;
    }
}