package com.bridgelabz.model;

public class Address {

    private int addressId;
    private int contactId;
    private String street;
    private String city;
    private String state;
    private String pincode;

    public Address(){}

    public Address(int addressId, int contactId, String street, String city, String state, String pincode) {
        this.addressId = addressId;
        this.contactId = contactId;
        this.street = street;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    public Address(int contactId, String street, String city, String state, String pincode) {
        this.contactId = contactId;
        this.street = street;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }


    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public int getContactId() {
        return contactId;
    }

    public void setContactId(int contactId) {
        this.contactId = contactId;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }


    @Override
    public String toString() {
        return "Address{" +
                "addressId=" + addressId +
                ", contactId=" + contactId +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", pincode='" + pincode + '\'' +
                '}';
    }
}
