package me.tr.jgot.components.components;

import me.tr.jgot.annotations.instancer.Name;

public class Person {
    private static final int ADULT_AGE = 21;
    private final String name;
    private final String surname;
    private int age;

    public Person(@Name("name") String name,
                  @Name("surname") String surname) {
        this.name = name;
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", age=" + age +
                '}';
    }
}