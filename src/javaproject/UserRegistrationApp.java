package javaproject;

import java.util.Scanner;

public class UserRegistrationApp{

    static String applicationName = "User Registration System";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to " + applicationName);
        System.out.println("----------------------------");

        
        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();
        

        System.out.print("Enter Username: ");
        String username = sc.next();

        System.out.print("Enter Password: ");
        String password = sc.next();

        System.out.print("Enter Age: ");
        String ageInput = sc.next();  
        Integer age = Integer.valueOf(ageInput);
        System.out.println(age.getClass().getSimpleName());
        

        boolean isActive = false;
        AccountStatus status;

        
        if (age >= 18) {
            isActive = true;
            status = AccountStatus.ACTIVE;
        } else {
            status = AccountStatus.INACTIVE;
        }

      
        UserAccount user = new UserAccount( );
        user.setAccount(userId,username, password, age, isActive);
                
        String[] loginAttempts = new String[3];

        System.out.println("\nLogin Attempts:");

        for (int i = 0; i < loginAttempts.length; i++) {

            System.out.print("Enter password attempt " + (i + 1) + ": ");
            loginAttempts[i] = sc.next();

            if (!loginAttempts[i].equals(user.password)) {
                System.out.println("Invalid password. Access denied.");
                status = AccountStatus.BLOCKED;
               
                   
            } else {
                System.out.println("Login successful");
                break;
              
            }
        }

        
        System.out.println("\nRegistration Summary:");
        System.out.println("---------------------");

        System.out.print("User ID: ");
        System.out.println(user.userId);

        System.out.println("Username: " + user.username);

        System.out.printf("Age: %d\n", user.age);
        System.out.printf("Account Active: %b\n", user.isActive);
        System.out.printf("Account Status: %s\n", status);

     
    }
}
