package com.usermanagement.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class NestedUser {

    private String firstName;
    private String lastName;
    private Address address;
    private Company company;

    // --- Nested: Address ---
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Address {
        private String address;
        private String city;
        private String country;

        public Address() {}
        public Address(String address, String city, String country) {
            this.address = address;
            this.city    = city;
            this.country = country;
        }
        // getters/setters...
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
    }

    // --- Nested: Company ---
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Company {
        private String name;
        private String department;

        public Company() {}
        public Company(String name, String department) {
            this.name       = name;
            this.department = department;
        }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDepartment() { return department; }
        public void setDepartment(String department) { this.department = department; }
    }

    public NestedUser() {}

    // Getters/Setters for outer class
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
}
