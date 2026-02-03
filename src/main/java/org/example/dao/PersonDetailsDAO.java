package org.example.dao;

import org.example.config.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class PersonDetailsDAO {

    public void createTable() {
        String createTableSql =
                "CREATE TABLE  IF NOT EXISTS person_details_test (" +
                        "id BIGSERIAL PRIMARY KEY, " +
                        "passportNumber VARCHAR(255) NOT NULL, " +
                        "address VARCHAR(255) NOT NULL" +
                        ");";


        try (Connection con = DatabaseConnection.getConnection();
             Statement statement = con.createStatement()) {

            statement.executeUpdate(createTableSql);
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }

    }

    public void save(String passportNumber, String address) {

        String sql = "INSERT INTO person_details_test (passportNumber, address) values (' " + passportNumber + " ','" + address + " ')";

        try (Connection con = DatabaseConnection.getConnection();
             Statement statement = con.createStatement()) {

            statement.executeUpdate(sql);
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }
}
