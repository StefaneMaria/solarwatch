package com.maximussolar.solarwatch.entity;

import com.maximussolar.solarwatch.entity.enums.TicketType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "ticket")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketType type;

    @Setter
    @Column(name = "date_time", nullable = false)
    private LocalDateTime dateTime;

    @Setter
    @Column(columnDefinition = "TEXT", nullable = false)
    private String reason;

    @Setter
    @Column(columnDefinition = "TEXT")
    private String resolution;

    @Setter
    @ManyToOne
    @JoinColumn(name = "power_plant_id", nullable = false)
    private PowerPlant powerPlant;

    @Setter
    @ManyToOne
    @JoinColumn(name = "registered_by_id", nullable = false)
    private User registeredBy;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Ticket(TicketType type, LocalDateTime dateTime, String reason, String resolution, PowerPlant powerPlant, User registeredBy) {
        this.type = type;
        this.dateTime = dateTime;
        this.reason = reason;
        this.resolution = resolution;
        this.powerPlant = powerPlant;
        this.registeredBy = registeredBy;
    }
}
