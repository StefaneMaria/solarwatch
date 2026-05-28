package com.maximussolar.solarwatch.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "manufacturer")
@Getter
public class Manufacturer {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Setter
    @Column(nullable = false, unique = true)
    private String name;

    public Manufacturer(String name) {
        this.name = name;
    }
}
