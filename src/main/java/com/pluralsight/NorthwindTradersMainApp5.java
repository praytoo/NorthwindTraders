package com.pluralsight;

import javax.sql.DataSource;
import java.sql.*;
import java.util.Scanner;
import org.apache.commons.dbcp2.BasicDataSource;
import org.w3c.dom.CDATASection;

import static java.lang.System.out;

public class NorthwindTradersMainApp5 {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup");
        boolean endProgram = false;
        while (!endProgram) {
            endProgram = homeScreen(dataSource);
        }
        scanner.close();
    }

    public static boolean homeScreen(DataSource dataSource) {
        String options = ("""
                What do you want to do?
                 1) Display all products
                 2) Display all customers
                 3) Display all categories
                 0) Exit
                Select an option:
                """);
        out.println(options);
        switch (getNumberChoice(options)) {
            case 1:
                displayAllProducts(dataSource);
                break;
            case 2:
                displayAllCustomers(dataSource);
                break;
            case 3:
                displayAllCategories(dataSource);
                break;
            case 0:
                System.exit(0);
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

    public static void displayAllProducts(DataSource dataSource) {
        try (Connection connection = dataSource.getConnection();

             PreparedStatement preparedStatement = connection.prepareStatement("SELECT productId, productName, unitPrice, unitsInStock FROM products;");

             ResultSet resultSet = preparedStatement.executeQuery();) {

            while (resultSet.next()) {
                System.out.println(" Product ID: " + resultSet.getString(1) + "\n " + "Product Name: " + resultSet.getString(2) + "\n " + "Unit Price: " + resultSet.getInt(3) + "\n " + "Units In Stock: " + resultSet.getInt(4) + "\n-----------");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void displayAllCustomers(DataSource dataSource) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement("SELECT contactName, companyName, city, country, phone FROM customers ORDER BY country;");

             ResultSet resultSet = preparedStatement.executeQuery();) {

            while (resultSet.next()) {
                System.out.println(" Contact Name: " + resultSet.getString(1) + "\n " + "Company Name: " + resultSet.getString(2) + "\n " + "City: " + resultSet.getString(3) + "\n " + "Country: " + resultSet.getString(4) + "\n " + "Phone Number: " + resultSet.getString(5) + "\n-----------");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void displayAllCategories(DataSource dataSource) {
        try (Connection connection = dataSource.getConnection();) {

            try (PreparedStatement preparedStatement = connection.prepareStatement("SELECT categoryID, categoryName FROM categories;");

                 ResultSet resultSet = preparedStatement.executeQuery();) {
                while (resultSet.next()) {
                    System.out.println(" Category ID: " + resultSet.getInt(1) + "\n " + "Category Name: " + resultSet.getString(2) + "\n-----------");
                }
            }
            String option = ("Input the category ID to display all available products in that category");
            out.println(option);
            int productId = Integer.parseInt(scanner.nextLine());

            try (PreparedStatement preparedStatement2 = connection.prepareStatement("SELECT productId, productName, unitPrice, unitsInStock FROM products WHERE categoryID = ?;");) {

                preparedStatement2.setInt(1, productId);

                try (ResultSet resultSet2 = preparedStatement2.executeQuery();) {

                    while (resultSet2.next()) {
                        System.out.println(" Product ID: " + resultSet2.getString(1) + "\n " + "Product Name: " + resultSet2.getString(2) + "\n " + "Unit Price: " + resultSet2.getInt(3) + "\n " + "Units In Stock: " + resultSet2.getInt(4) + "\n-----------");
                    }
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
