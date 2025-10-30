package com.pluralsight;

public class Person implements Comparable<Person> {
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    @Override
    public int compareTo(Person person) {
        int lastNameResult = this.lastName.compareTo(person.lastName);
        return lastNameResult == 0 ? this.firstName.compareTo(person.firstName) : lastNameResult;
    }

    @Override
    public String toString() {
        return firstName + " | " +
                lastName + " | " +
                age;
    }
}
