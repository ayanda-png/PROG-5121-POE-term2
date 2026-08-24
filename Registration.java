/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mychatapp;

/**
 *
 * @author mamelodi
 */
public class Registration {

    private final String username;
    private final String password;
    private final String phoneNumber;

    // Constructor
    public Registration(String username, String password, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    // Check username
    public boolean checkUsername() {

        return username.contains("_") && username.length() <= 5;
    }

    // Check password
    public boolean checkPassword() {

        if (password.length() < 8) {
            return false;
        }

        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        for (int a = 0; a < password.length(); a++) {

            char ch = password.charAt(a);

            if (Character.isUpperCase(ch)) {
                hasCapital = true;
            }

            if (Character.isDigit(ch)) {
                hasNumber = true;
            }

            if (!Character.isLetterOrDigit(ch)) {
                hasSpecial = true;
            }
        }

        return hasCapital && hasNumber && hasSpecial;
    }

    
    public boolean checkPhoneNumber() {

        String phonePattern = "0656210873";

        return phoneNumber.matches(phonePattern);
    }

    // Registration messages
    public String registerUser() {

        if (!checkUsername()) {
            return "Username is not correctly inputted; please make sure that your username contains an underscore and is no more than five characters long.";
        }

        if (!checkPassword()) {
            return "Password is  incorrect ; please make sure that the password has at least eight characters, a capital letter, a number, and a special character.";
        }

        if (!checkPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        return "your registration is successful";
    }

    boolean checkUserName() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    boolean checkPasswordComplexity() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    boolean checkCellPhoneNumber() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
    

