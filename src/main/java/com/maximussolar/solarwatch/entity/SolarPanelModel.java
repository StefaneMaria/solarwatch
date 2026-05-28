package com.maximussolar.solarwatch.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "solar_panel_model")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SolarPanelModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Setter
    @ManyToOne
    @JoinColumn(name = "manufacturer_id", nullable = false)
    private Manufacturer manufacturer;

    @Setter
    @Column(name = "power_wp", nullable = false)
    private Double powerWp;

    public SolarPanelModel(Manufacturer manufacturer, Double powerWp) {
        this.manufacturer = manufacturer;
        this.powerWp = powerWp;
    }
}
