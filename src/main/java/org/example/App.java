package org.example;


import org.example.dao.PersonDAO;
import org.example.dao.PersonDetailsDAO;
import org.example.models.Person;
import org.example.models.PersonDetails;

import java.util.Optional;

public class App
{
    public static void main( String[] args )
    {

        Person person = new Person("Lolik", 99);

        PersonDAO personDAO = new PersonDAO();
        personDAO.createTable();
       //personDAO.save(person.getName(), person.getAge());

        System.out.println("----------------------------------------");
        personDAO.findAll().forEach(System.out::println);
        System.out.println("----------------------------------------");
        personDAO.findById(1).ifPresent(System.out::println);
        System.out.println("----------------------------------------");
        //personDAO.update(1, "Bobi", 17).ifPresent(System.out.println("данные обновлены"));
        personDAO.delete(7);


/*        PersonDetails personDetails = new PersonDetails("LP854FR","Jana Pavla 2/47");
        PersonDetailsDAO personDetailsDAO = new PersonDetailsDAO();
        personDetailsDAO.createTable();
        personDetailsDAO.save(personDetails.getPassportNumber(), personDetails.getAddress());*/

    }
}
