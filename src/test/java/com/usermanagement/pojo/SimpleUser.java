package com.usermanagement.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SimpleUser {

    private String firstName;
    private String lastName;
    private String email;
    private int age;

    // No-arg constructor (required for Jackson deserialization)
    public SimpleUser() {}

    // All-args constructor
    public SimpleUser (String firstName, String lastName, String email, int age) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.email     = email;
        this.age       = age;
    }

    // Getters and Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}
