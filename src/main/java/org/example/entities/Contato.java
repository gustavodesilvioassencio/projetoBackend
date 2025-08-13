package org.example.entities;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Contato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "telefone", nullable = false, length = 100)
    private String telefone;
    @Column(name = "celular", nullable = false, unique = true, length = 100)
    private String celular;
    @Column(name = "email", nullable = false, unique = true, length = 14)
    private String email;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Contato() {
    }
}