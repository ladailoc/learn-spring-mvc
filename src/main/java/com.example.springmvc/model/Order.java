package com.example.springmvc.model;

public class Order {
    private Person person; // Mối quan hệ với Person
    public Order() {
    }

    public Order(Person person) {
        this.person = person;
    }
    public Person getPerson() {
        return person;
    }
    public void setPerson(Person person) {
        this.person = person;
    }
}
