package com.neobank.main;

import com.neobank.dao.UserDAO;
import com.neobank.model.User;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        UserDAO userDAO =
                new UserDAO();

        while (true) {

            System.out.println("\n===== NEO BANK SYSTEM =====");

            System.out.println("1. Register");

            System.out.println("2. Login");

            System.out.println("3. Deposit");

            System.out.println("4. Withdraw");

            System.out.println("5. Check Balance");

            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Full Name: ");
                    String name =
                            scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email =
                            scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String password =
                            scanner.nextLine();

                    System.out.print("Enter Balance: ");
                    double balance =
                            scanner.nextDouble();

                    scanner.nextLine();

                    User user =
                            new User(
                                    name,
                                    email,
                                    password,
                                    balance
                            );

                    userDAO.registerUser(user);

                    break;

                case 2:

                    System.out.print("Enter Email: ");
                    String loginEmail =
                            scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPassword =
                            scanner.nextLine();

                    userDAO.loginUser(
                            loginEmail,
                            loginPassword
                    );

                    break;

                case 3:

                    System.out.print("Enter Email: ");
                    String depositEmail =
                            scanner.nextLine();

                    System.out.print("Enter Amount: ");
                    double depositAmount =
                            scanner.nextDouble();
                    scanner.nextLine();

                    userDAO.depositMoney(
                            depositEmail,
                            depositAmount
                    );

                    break;

                case 4:

                    System.out.print("Enter Email: ");
                    String withdrawEmail =
                            scanner.nextLine();

                    System.out.print("Enter Amount: ");
                    double withdrawAmount =
                            scanner.nextDouble();
                    scanner.nextLine();

                    userDAO.withdrawMoney(
                            withdrawEmail,
                            withdrawAmount
                    );

                    break;

                case 5:

                    System.out.print("Enter Email: ");
                    String balanceEmail =
                            scanner.nextLine();

                    userDAO.checkBalance(
                            balanceEmail
                    );

                    break;

                case 6:

                    System.out.println(
                            "Thank You For Using NeoBank"
                    );

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice"
                    );
            }
        }
    }
}