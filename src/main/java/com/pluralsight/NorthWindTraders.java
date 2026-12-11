package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.*;
import java.util.Scanner;

public class NorthWindTraders {

    public static void main(String[] args) {

        //!Creating database
        BasicDataSource dataConnection = new BasicDataSource();

        //?Connecting to my database
        dataConnection.setUrl("jdbc:mysql://localhost:3306/northwind");
        //?setting username and password and having the system go get it
        dataConnection.setUsername(System.getenv("USERNAME"));
        dataConnection.setPassword(System.getenv("PASSWORD"));

        //?Creating my scanner for user inputs
        Scanner  input = new Scanner(System.in);


        try (
                Connection connection = dataConnection.getConnection()
        ) {

         //*Creating a loop to go through my menu options
            while(true) {

                //*My Menu
                System.out.println("""
                        What do you want to do?
                         1) Display All Products
                         2) Display all Customers
                         3) Display all Categories
                         4) Display Products by Category Id
                         0) Exit the app
                        Options:""");

                //*Creating the switch for the menu options
                switch (input.nextInt()) {
                    case 0 -> {
                        System.out.println("Peace!!");
                        System.exit(0);
                    }
                    case 1 -> displayAllProducts(connection);
                    case 2 -> displayAllCustomers(connection);
                    case 3 -> displayAllCategories(connection);
                    case 4 -> displayAllProductsByCategoryID(connection, input);
                }
            }

        }catch (Exception e){

            System.out.println("Couldn't connected to the database " + e.getMessage());
        }

    }

    //!Creating a method that displays all products from the database
    public static void displayAllProducts(Connection connection) throws SQLException {

        //?Writing the query
        String query = """
                Select
                    ProductID,
                    ProductName,
                    UnitPrice,
                    UnitsInStock
                From
                    Products
        """;

        try (
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();

                ){
            //*Print the results of the query
            printResults(resultSet);



        }catch (SQLException e){
            System.out.println("Couldn't get all products  " + e.getMessage());
        }




    }

    //!Creating a method that displays all customers from the database
    public static void displayAllCustomers(Connection connection) throws SQLException {

        //?Writing the query
        String query = """
                Select
                    Phone,
                    ContactName,
                    CompanyName,
                    City,
                    Country
                From
                    customers
                Order By
                     country
        """;

        try (
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();

        ){
            //*Print the results of the query
            printResults(resultSet);



        }catch (SQLException e){
            System.out.println("Couldn't get all customers  " + e.getMessage());
        }




    }


    //!Creating a method that displays all categories from the database
    public static void displayAllCategories(Connection connection) throws SQLException {

        //?Writing the query
        String query = """
                Select
                    CategoryID,
                    CategoryName
                From
                    categories
                Order By
                     CategoryID
        """;

        try (
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();

        ){
            //*Print the results of the query
            printResults(resultSet);



        }catch (SQLException e){
            System.out.println("Couldn't get all categories  " + e.getMessage());
        }




    }

    //!Creating a method that displays all products from the database by the category ID
    public static void displayAllProductsByCategoryID(Connection connection, Scanner scanner) throws SQLException {

       scanner.nextLine();

        //*Prompting users for the id
        System.out.println("Please enter the category ID for the product:");
        //*Storing the id for the user
        String categoryID = scanner.nextLine();

        //?Writing the query
        String query = """
                Select
                    ProductID,
                    ProductName,
                    UnitPrice,
                    UnitsInStock
                From
                    Products
                Where
                    CategoryID = ?
        """;

        try (
                PreparedStatement statement = connection.prepareStatement(query);
        ){
            //*replace the ? in a safe way to avoid sql injection attacks
            statement.setString(1, categoryID);

            try(
                    ResultSet resultSet = statement.executeQuery();
                    )
            {
                //*Print the results of the query
                printResults(resultSet);


            }catch (SQLException e){
                System.out.println("Couldn't get product by category ID  " + e.getMessage());
            }


        }catch (SQLException e){
            System.out.println("Couldn't get all products  " + e.getMessage());
        }




    }


    //this method will be used in the displayMethods to actually print the results to the screen
    public static void printResults(ResultSet results) throws SQLException {
        //get the meta data so we have access to the field names
        ResultSetMetaData metaData = results.getMetaData();
        //get the number of rows returned
        int columnCount = metaData.getColumnCount();

        //this is looping over all the results from the DB
        while(results.next()){

            //loop over each column in the rown and display the data
            for (int i = 1; i <= columnCount; i++) {
                //gets the current colum name
                String columnName = metaData.getColumnName(i);
                //get the current column value
                String value = results.getString(i);
                //print out the column name and column value
                System.out.println(columnName + ": " + value + " ");
            }

            //print an empty line to make the results prettier
            System.out.println();

        }

    }
}
