package org.example.models;

public class PersonDetails {
   private long id;
   private String passportNumber;
   private String address;

    public PersonDetails(String passportNumber, String address) {
        this.passportNumber = passportNumber;
        this.address = address;
    }
    public long getId() {
        return id;
    }
    public String getPassportNumber() {
        return passportNumber;
    }

    public String getAddress() {
        return address;
    }

}
