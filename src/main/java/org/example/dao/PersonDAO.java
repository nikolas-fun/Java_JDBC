package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.models.Person;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class PersonDAO {


    public void createTable()
    {
        String createTableSql =
                "CREATE TABLE  IF NOT EXISTS person_test (" +
                        "id BIGSERIAL PRIMARY KEY, " +
                        "name VARCHAR(255) NOT NULL, " +
                        "age INTEGER NOT NULL" +
                        ");";


        try(Connection con = DatabaseConnection.getConnection();
            Statement statement = con.createStatement()){

            statement.executeUpdate(createTableSql);
        }
        catch (SQLException sqlException){
            sqlException.printStackTrace();
        }

    }

    public void save(String name, int age){

        String sql = "INSERT INTO person_test (name,age) values (' " + name + " ','" + age + " ')";

        try(Connection con = DatabaseConnection.getConnection();
            Statement statement = con.createStatement()){

            statement.executeUpdate(sql);
        }
        catch (SQLException sqlException){
            sqlException.printStackTrace();
        }

    }

}
