package org.example.models;

public class Person {

    private long id;
    private String name;
    private int age;

    public Person( String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Person() {}

    public long getId() {
        return id;
    }

    public String getName() {return name;}

    public int getAge() {return age;}

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
