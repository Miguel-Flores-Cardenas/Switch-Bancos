package com.miguelflores.paymentswitch.Model;

import jakarta.persistence.*;

@Entity
@Table(name="client")
public class Client {
    @Id
    @GeneratedValue
    private Long id;

    @Column(unique = true, nullable = false, length=8)
    private String dni;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String passwordHash;

    public Client(String dni, String name, String passwordHash){
        this.dni=dni;
        this.name=name;
        this.passwordHash=passwordHash;
    }
    protected Client(){}
}
