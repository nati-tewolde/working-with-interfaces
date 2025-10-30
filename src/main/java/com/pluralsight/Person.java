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
        if (lastNameResult != 0) {
            return lastNameResult;
        }

        int firstNameResult = this.firstName.compareTo(person.firstName);
        if (firstNameResult != 0) {
            return firstNameResult;
        }

        return Integer.compare(this.age, person.age);
    }

    @Override
    public String toString() {
        return lastName + ", " +
                firstName + ", " +
                age;
    }
}
