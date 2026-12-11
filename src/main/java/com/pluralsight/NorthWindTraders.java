package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class NorthWindTraders {

    public static void main(String[] args) {

        //!Creating database
        BasicDataSource dataConnection = new BasicDataSource();

        //?Connecting to my database
        dataConnection.setUrl("jdbc:mysql://localhost:3306/northwind");
        //?setting username and password and having the system go get it
        dataConnection.setUsername(System.getenv("USERNAME"));
        dataConnection.setPassword(System.getenv("PASSWORD"));

        try (
                Connection connection = dataConnection.getConnection()
        ) {






        }catch (Exception e){

            System.out.println("Couldn't connected to the database " + e.getMessage());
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
