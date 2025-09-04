package com.samuel.crud_full_stack_angular.entity;

import jakarta.persistence.*;

//Anotaciones
@Entity
@Table(name = "customers")
public class Customer {
    //Llave primaria
    @Id
    //Anotacion para crear IDs autoincrementables
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String firstName;
    private String lastName;
    //Anotacion restrictiva para que ese campo sea unico
    @Column(unique = true, nullable = false)
    private String email;

    public Customer() {
    }

    public Customer(Integer id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
