package com.joysistvi.s13.activity;

public class UserAccount {
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String email;
    private String password;

    public UserAccount(String firstName, String middleName, String lastName,
                       String address, String email, String password) {
        setFirstName(firstName);
        setMiddleName(middleName);
        setLastName(lastName);
        setAddress(address);
        setEmail(email);
        setPassword(password);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Invalid email format.");
            this.email = null;
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password != null && password.length() > 8) {
            this.password = password;
        } else {
            System.out.println("Password must be longer than 8 characters.");
            this.password = null;
        }
    }

    @Override
    public String toString() {
        String fullName = firstName + " " + middleName + " " + lastName;
        return "=== Account Details ===\n"
                + "Full Name: " + fullName + "\n"
                + "Email: " + email + "\n"
                + "Address: " + address;
    }
}