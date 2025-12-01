package com.pluralsight;

import java.sql.*;

public class NorthwindTradersMainApp {
    public static void main(String[] args) {
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", "yearup");

            Statement statement = connection.createStatement();

            String query = "SELECT * FROM products;";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                System.out.println(resultSet.getString("ProductName"));
            }

            connection.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
