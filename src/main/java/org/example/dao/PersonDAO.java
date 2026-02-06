package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.models.Person;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
            PreparedStatement preparedStatement = con.prepareStatement(createTableSql)){

           preparedStatement.execute();
        }
        catch (SQLException sqlException){
            sqlException.printStackTrace();
        }
    }

    public void save(String name, int age){

        String sql = "INSERT INTO person_test (name,age) values (?,?)";

        try(Connection con = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = con.prepareStatement(sql)){

            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, age);
            preparedStatement.execute();
        }
        catch (SQLException sqlException){
            sqlException.printStackTrace();
        }

    }


    public Optional<Person> findById(int id){
        String sql = "SELECT * FROM person_test WHERE id = ?";

        try(Connection con = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = con.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
           ResultSet  result =  preparedStatement.executeQuery();// Ivan 25

           if (result.next()){
               return  Optional.of(new Person(result.getString("name"), result.getInt("age")));
           }
        }
        catch (SQLException sqlException){
            sqlException.printStackTrace();
        }
        return Optional.empty();
    }


    public List<Person> findAll() {
        String sql = "SELECT * FROM person_test";
        List<Person> listPersonFromDb = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = con.prepareStatement(sql)) {
            ResultSet resultfromDB = preparedStatement.executeQuery();

            while(resultfromDB.next()){
                listPersonFromDb.add(mapRow(resultfromDB));
            }

        }

        catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return listPersonFromDb;
    }

    private Person mapRow(ResultSet resultSet) throws SQLException {
        Person person = new Person();
        person.setId(resultSet.getLong("id"));
        person.setName(resultSet.getString("name"));
        person.setAge(resultSet.getInt("age"));

        return person;
    }
    public Optional<Person> update(int id, String name, int age){
        String sql = "UPDATE person_test SET name = ?, age = ? WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = con.prepareStatement(sql)) {

            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, age);
            preparedStatement.setInt(3, id);
            ResultSet result = preparedStatement.executeQuery();

            if (result.next()){
                return Optional.of(new Person(name, age));
            }
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }

        return Optional.empty();
    }
    public Optional<Person> delete(int id){
        String sql = "DELETE FROM person_test WHERE id = ?";
        try(Connection con = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = con.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            preparedStatement.executeQuery();// Ivan 25


        }
        catch (SQLException sqlException){
            sqlException.printStackTrace();
        }
        return Optional.empty();
    }


}
