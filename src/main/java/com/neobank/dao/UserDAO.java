package com.neobank.dao;

import com.neobank.model.User;
import com.neobank.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public void registerUser(User user) {

        String query =
                "INSERT INTO users(full_name,email,password,balance) VALUES(?,?,?,?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(
                    1,
                    user.getFullName()
            );

            preparedStatement.setString(
                    2,
                    user.getEmail()
            );

            preparedStatement.setString(
                    3,
                    user.getPassword()
            );

            preparedStatement.setDouble(
                    4,
                    user.getBalance()
            );

            int rows =
                    preparedStatement.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "User Registered Successfully"
                );

            } else {

                System.out.println(
                        "User Registration Failed"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public boolean loginUser(String email, String password) {

        String query =
                "SELECT * FROM users WHERE email=? AND password=?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(1, email);

            preparedStatement.setString(2, password);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                System.out.println(
                        "Login Successful"
                );

                return true;

            } else {

                System.out.println(
                        "Invalid Email or Password"
                );

                return false;
            }

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public void depositMoney(
            String email,
            double amount
    ) {

        String query = "UPDATE users SET balance = balance + ? WHERE email=?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setDouble(1, amount);

            preparedStatement.setString(2, email);

            int rows =
                    preparedStatement.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Money Deposited Successfully"
                );
                saveTransaction(
                        email,
                        "DEPOSIT",
                        amount
                );

            } else {

                System.out.println(
                        "Deposit Failed"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void withdrawMoney(
            String email,
            double amount
    ) {

        String selectQuery =
                "SELECT balance FROM users WHERE email=?";

        String updateQuery =
                "UPDATE users SET balance = balance - ? WHERE email=?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement selectStatement =
                    connection.prepareStatement(selectQuery);

            selectStatement.setString(1, email);

            ResultSet resultSet =
                    selectStatement.executeQuery();

            if (resultSet.next()) {

                double currentBalance =
                        resultSet.getDouble("balance");

                if (currentBalance >= amount) {

                    PreparedStatement updateStatement =
                            connection.prepareStatement(updateQuery);

                    updateStatement.setDouble(1, amount);

                    updateStatement.setString(2, email);

                    int rows =
                            updateStatement.executeUpdate();

                    if (rows > 0) {

                        System.out.println(
                                "Withdrawal Successful"
                        );
                        saveTransaction(
                                email,
                                "WITHDRAW",
                                amount
                        );

                    } else {

                        System.out.println(
                                "Withdrawal Failed"
                        );
                    }

                } else {

                    System.out.println(
                            "Insufficient Balance"
                    );
                }

            } else {

                System.out.println(
                        "User Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void checkBalance(String email) {

        String query =
                "SELECT balance FROM users WHERE email=?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(1, email);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                double balance =
                        resultSet.getDouble("balance");

                System.out.println(
                        "Current Balance: " + balance
                );

            } else {

                System.out.println(
                        "User Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void saveTransaction(
            String email,
            String type,
            double amount
    ) {

        String query =
                "INSERT INTO transactions(email,type,amount) VALUES(?,?,?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(1, email);

            preparedStatement.setString(2, type);

            preparedStatement.setDouble(3, amount);

            preparedStatement.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
