package com.pluralsight;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class App {
    final static Logger logger = LogManager.getLogger(App.class);
    public static void main(String[] args) throws SQLException {
//        logMeLikeYouDo("☕ ");

        getCitiesFromDb();
    }

    private static void getCitiesFromDb() throws SQLException {
        Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/world",
                "root",
                "");

        String query = "SELECT Name FROM city WHERE CountryCode = 'USA'";
        Statement statement = connection.createStatement();
        ResultSet results = statement.executeQuery(query);

        // process the results
        while (results.next()) {
            String city = results.getString("Name");
            System.out.println(city);
        }
        // 3. Close the connection
        connection.close();
    }

    private static void logMeLikeYouDo(String input) {
        if (logger.isDebugEnabled()) {
            logger.debug("This is debug : " + input);
        }
        if (logger.isInfoEnabled()) {
            logger.info("This is info : " + input);
        }
        logger.warn("This is warn : " + input);
        logger.error("This is error : " + input);
        logger.fatal("This is fatal : " + input);
    }

}

