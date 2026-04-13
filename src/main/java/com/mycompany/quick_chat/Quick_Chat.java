/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quick_chat;

/**
 *
 * @author Bokang
 */
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.ArrayList;

class Login {
    private String username;
    private String firstname;
    private String surname;
    private String password;
    private String cellphoneNo;

    private  ArrayList<String> usernames     = new ArrayList<>();
    private  ArrayList<String> passwords     = new ArrayList<>();
    private  ArrayList<String> cellphoneNums = new ArrayList<>();

    public String getUsername()  { return username; }
    public String getFirstName() { return firstname; }
    public String getSurname()   { return surname; }
    public String getPassword()  { return password; }
    public String getCellphone() { return cellphoneNo; }

    public void setFirstName(String firstName) { this.firstname = firstName; }
    public void setSurname(String lastName)    { this.surname = lastName; }

    boolean checkUsername(String user) {
        boolean isValid = user.length() <= 5 && user.contains("_");
        if (isValid) {
            System.out.println("Username successfully captured.");
            this.username = user;
            return true;
        } else {
            System.out.println("Username incorrectly formatted: must contain '_' and be 5 characters or fewer.");
            return false;
        }
    }

    boolean checkPassword(String pass) {
        boolean passLength     = pass.length() >= 8;
        boolean hasDigits      = Pattern.compile("[0-9]").matcher(pass).find();
        boolean hasUppercase   = Pattern.compile("[A-Z]").matcher(pass).find();
        boolean hasSpecialChar = Pattern.compile("[^a-zA-Z0-9]").matcher(pass).find();
        boolean isValid = passLength && hasDigits && hasUppercase && hasSpecialChar;

        if (isValid) {
            System.out.println("Password successfully captured.");
            this.password = pass;
            return true;
        } else {
            System.out.println("Password incorrectly formatted: needs 8+ chars, a digit, a capital letter, and a special character.");
            return false;
        }
    }

    boolean checkCellPhone(String phone) {
        boolean isValid = phone.matches("^\\+\\d{2}\\d{9}$");
        if (isValid) {
            System.out.println("Cellphone number successfully captured.");
            this.cellphoneNo = phone;
            return true;
        } else {
            System.out.println("Cellphone number incorrectly formatted: include international code, 12 digits total (e.g. +27XXXXXXXXX).");
            return false;
        }
    }

    public void register_user(Scanner sc) {
        
            System.out.println("\n====== REGISTER ======");
            System.out.println("Enter username:");
            String user = sc.nextLine();
            System.out.println("Enter password:");
            String pass = sc.nextLine();
            System.out.println("Enter cellphone number:");
            String phone = sc.nextLine();

            if (checkUsername(user) && checkPassword(pass) && checkCellPhone(phone)) {
                usernames.add(this.username);
                passwords.add(this.password);
                cellphoneNums.add(this.cellphoneNo);
                System.out.println("Registration complete.");
            } else {
                System.out.println("Registration failed. Please ensure all details are correctly formatted.");
            }
        
    }

    public void user_login(Scanner sc) {
        if (usernames.isEmpty()) {
            System.out.println("No users registered yet.");
            return;
        }

        
            int attempts = 3;
            boolean success = false;

            System.out.println("\n====== LOGIN ======");

            while (attempts > 0 && !success) {
                System.out.println("Enter username:");
                String user = sc.nextLine();
                System.out.println("Enter password:");
                String pass = sc.nextLine();
                System.out.println("Enter cellphone number:");
                String phone = sc.nextLine();

                boolean found = false;
                for (int i = 0; i < usernames.size(); i++) {
                    if (usernames.get(i).equals(user) &&
                        passwords.get(i).equals(pass) &&
                        cellphoneNums.get(i).equals(phone)) {
                        found = true;
                        break;
                    }
                }

                if (found) {
                    System.out.println("Login successful. Welcome back!");
                    success = true;
                } else {
                    attempts--;
                    if (attempts > 0) {
                        System.out.println("Invalid details. Attempts remaining: " + attempts);
                    } else {
                        System.out.println("Too many failed attempts. Account is now blocked.");
                    }
                }
            }
        }
    }



public class Quick_Chat {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Login account = new Login();
            int choice;

            do {
                System.out.println("\n====== MENU ======");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.println("Enter menu option:");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> account.register_user(sc);
                    case 2 -> account.user_login(sc);
                    case 3 -> System.out.println("Goodbye.");
                    default -> System.out.println("Invalid choice.");
                }
            } while (choice != 3);
        }
    }
}
