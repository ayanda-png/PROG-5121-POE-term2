/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mychatapp;

/**
 *
 * @author mamelodi
 */
public class Login {

    private final String registeredUsername;
    private final String registeredPassword;

    private final String firstName;
    private final String lastName;

    // Constructor
    public Login(String registeredUsername, String registeredPassword,
                 String firstName, String lastName) {

        this.registeredUsername = registeredUsername;
        this.registeredPassword = registeredPassword;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Checks if login details match the registered details
    public boolean loginUser(String username, String password) {

        return username.equals(registeredUsername)
                && password.equals(registeredPassword);
    }

    
    public String returnLoginStatus(String username, String password) {

        if (loginUser(username, password)) {

            return "Welcome " + firstName + " " + lastName
                    + ", it is great to see you again.";
        }

        return "Username or password is incorrect.";
    }
}
    

