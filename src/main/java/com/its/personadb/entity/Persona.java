package com.its.personadb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "persona")
@Getter
@Setter
@ToString
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "cognome")
    private String cognome;

    @Column(name = "eta")
    private Integer eta;

    @ToString.Exclude
    @Column(name = "mail")
    private String mail;

    @ToString.Exclude
    @Column(name = "indirizzo")
    private String indirizzo;
}