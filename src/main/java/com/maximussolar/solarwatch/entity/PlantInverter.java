package com.maximussolar.solarwatch.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "plant_inverter")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PlantInverter {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Setter
    @ManyToOne
    @JoinColumn(name = "power_plant_id", nullable = false)
    private PowerPlant powerPlant;

    @Setter
    @ManyToOne
    @JoinColumn(name = "inverter_model_id", nullable = false)
    private InverterModel inverterModel;

    @Setter
    @Column(nullable = false)
    private Integer quantity;

    public PlantInverter(InverterModel inverterModel, Integer quantity) {
        this.inverterModel = inverterModel;
        this.quantity = quantity;
    }

    public Double getTotalPowerKw() {
        return this.inverterModel.getPowerKw() * this.quantity;
    }

}
