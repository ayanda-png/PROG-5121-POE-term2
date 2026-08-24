/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mychatapp;

/**
 *
 * @author mamelodi
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.println("= REGISTRATION =");
            
            System.out.print(" p"
                    + "Please enter your first name: ");
            String firstName = input.nextLine();
            
            System.out.print(" Please enter your last name: ");
            String lastName = input.nextLine();
            
            System.out.print(" Please enter username: ");
            String username = input.nextLine();
            
            System.out.print("Enter password: ");
            String password = input.nextLine();
            
            System.out.print("Enter cell phone number: ");
            String cellPhoneNumber = input.nextLine();
            
            Registration registration =
                    new Registration(username, password, cellPhoneNumber);
            
            System.out.println();
            System.out.println(registration.registerUser());
            
            // Only continue to login if registration was successful
            if ((!registration.checkCellPhoneNumber() || !registration.checkUserName())
                     || !registration.checkPasswordComplexity()) {
            } else {
                System.out.println();
                System.out.println("===== LOGIN =====");
                
                System.out.print("Enter username: ");
                String loginUsername = input.nextLine();
                
                System.out.print("Enter password: ");
                String loginPassword = input.nextLine();
                
                Login login = new Login(
                        username,
                        password,
                        firstName,
                        lastName
                );
                
                System.out.println(
                        login.returnLoginStatus(loginUsername, loginPassword)
                );
            }
        }
    }
}
    

