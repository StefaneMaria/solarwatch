package com.maximussolar.solarwatch.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "Customer")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Setter
    @Column(nullable = false)
    private String name;

    @Setter
    @Column
    private String mail;

    @Setter
    @Column(name = "contact_number")
    private String contactNumber;

    @Setter
    @Column(name = "cpf_cnpj")
    private String cpfCnpj;

    @Setter
    @Embedded
    private Address address;

    @Setter
    @Column(nullable = false)
    private Boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Customer(String name, String mail, String contactNumber, String cpfCnpj, Address address, Boolean active) {
        this.name = name;
        this.mail = mail;
        this.contactNumber = contactNumber;
        this.cpfCnpj = cpfCnpj;
        this.address = address;
        this.active = active;
    }
}
