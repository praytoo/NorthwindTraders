package com.pluralsight;

import java.sql.*;

public class NorthwindTradersMainApp2 {
    public static void main(String[] args) {
        try {
            String user = args[0];
            String password = args[1];

            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", user, password);

            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM products GROUP BY productId, productName, unitPrice, unitsInStock;");

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                System.out.println(" Product ID: " + resultSet.getString(1) + "\n " + "Product Name: " + resultSet.getString(2) + "\n " +  "Unit Price: " + resultSet.getInt(3) + "\n " + "Units In Stock: " + resultSet.getInt(4) + "\n-----------");
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
