package com.maximussolar.solarwatch.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "inverter_model")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class InverterModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Setter
    @ManyToOne
    @JoinColumn(name = "manufacturer_id", nullable = false)
    private Manufacturer manufacturer;

    @Setter
    @Column(name = "power_kw", nullable = false)
    private Double powerKw;

    public InverterModel(Manufacturer manufacturer, Double powerKw) {
        this.manufacturer = manufacturer;
        this.powerKw = powerKw;
    }
}
