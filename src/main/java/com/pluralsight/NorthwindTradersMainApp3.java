package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

import static java.lang.System.out;

public class NorthwindTradersMainApp3 {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        boolean endProgram = false;
        while (!endProgram) {
            endProgram = homeScreen();
        }
        scanner.close();
    }
    public static boolean homeScreen(){
        String options = ("""
                What do you want to do?
                 1) Display all products
                 2) Display all customers
                 0) Exit
                Select an option:
                """);
        out.println(options);
        switch (getNumberChoice(options)){
            case 1:
                displayAllProducts();
                break;
            case 2:
                displayAllCustomers();
                break;
            case 0: System.exit(0);
                break;
            default:
                out.println("that's not an option");
                break;
        }
        return false;
    }
    public static int getNumberChoice(String options) {
        out.println(options);
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }
    public static void displayAllProducts() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", "yearup");

            preparedStatement = connection.prepareStatement("SELECT * FROM products GROUP BY productId, productName, unitPrice, unitsInStock;");

            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                System.out.println(" Product ID: " + resultSet.getString(1) + "\n " + "Product Name: " + resultSet.getString(2) + "\n " + "Unit Price: " + resultSet.getInt(3) + "\n " + "Units In Stock: " + resultSet.getInt(4) + "\n-----------");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if (preparedStatement != null) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
    public static void displayAllCustomers(){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", "yearup");

            preparedStatement = connection.prepareStatement("SELECT contactName, companyName, city, country, phone FROM customers ORDER BY country;");

            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                System.out.println(" Contact Name: " + resultSet.getString(1) + "\n " + "Company Name: " + resultSet.getString(2) + "\n " + "City: " + resultSet.getString(3) + "\n " + "Country: " + resultSet.getString(4) +  "\n " + "Phone Number: " + resultSet.getString(5) + "\n-----------");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if (preparedStatement != null) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
