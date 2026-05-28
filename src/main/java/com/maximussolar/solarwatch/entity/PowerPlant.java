package com.maximussolar.solarwatch.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "power_plant")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PowerPlant {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Setter
    @Column(nullable = false)
    private String name;

    @Setter
    @Column(name = "installation_date")
    private LocalDate installationDate;

    @Setter
    @Column(nullable = false)
    private Boolean active = true;

    @Setter
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @OneToMany(mappedBy = "powerPlant", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, orphanRemoval = true)
    private List<PlantPanel> panels = new ArrayList<>();

    @OneToMany(mappedBy = "powerPlant", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, orphanRemoval = true)
    private List<PlantInverter> inverters = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public PowerPlant(String name, LocalDate installationDate, Boolean active, Customer customer) {
        this.name = name;
        this.installationDate = installationDate;
        this.active = active;
        this.customer = customer;
    }

    public void addPanel(PlantPanel panel) {
        panels.add(panel);
        panel.setPowerPlant(this);
    }

    public void removePanel(PlantPanel panel) {
        panels.remove(panel);
        panel.setPowerPlant(null);
    }

    public void addInverter(PlantInverter inverter) {
        inverters.add(inverter);
        inverter.setPowerPlant(this);
    }

    public void removeInverter(PlantInverter inverter) {
        inverters.remove(inverter);
        inverter.setPowerPlant(null);
    }

}
