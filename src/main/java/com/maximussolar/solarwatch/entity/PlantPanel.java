package com.maximussolar.solarwatch.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "plant_panel")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PlantPanel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Setter
    @ManyToOne
    @JoinColumn(name = "power_plant_id", nullable = false)
    private PowerPlant powerPlant;

    @Setter
    @ManyToOne
    @JoinColumn(name = "solar_panel_model_id", nullable = false)
    private SolarPanelModel solarPanelModel;

    @Setter
    @Column(nullable = false)
    private Integer quantity;

    public PlantPanel(SolarPanelModel solarPanelModel, Integer quantity) {
        this.solarPanelModel = solarPanelModel;
        this.quantity = quantity;
    }

    public Double getTotalKwp() {
        return (this.solarPanelModel.getPowerWp() * this.quantity) / 1000.0;
    }

}
