package com.maximussolar.solarwatch.entity;

import com.maximussolar.solarwatch.entity.enums.PlantStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "monitoring_record")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MonitoringRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Setter
    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PlantStatus status;

    @Setter
    @Column(name = "daily_generation_kwh", nullable = false)
    private Double dailyGenerationKwh;

    @Setter
    @Column(columnDefinition = "TEXT")
    private String notes;

    @Setter
    @Column(name = "is_rainy_day", nullable = false)
    private Boolean rainyDay;

    @Setter
    @ManyToOne
    @JoinColumn(name = "power_plant_id", nullable = false)
    private PowerPlant powerPlant;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public MonitoringRecord(LocalDate date, PlantStatus status, Double dailyGenerationKwh, String notes, Boolean rainyDay, PowerPlant powerPlant) {
        this.date = date;
        this.status = status;
        this.dailyGenerationKwh = dailyGenerationKwh;
        this.notes = notes;
        this.rainyDay = rainyDay;
        this.powerPlant = powerPlant;
    }

    public boolean hasIssue() {
        return this.status == PlantStatus.ALERT || this.status == PlantStatus.OFFLINE;
    }

}
