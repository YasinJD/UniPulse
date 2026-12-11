package com.cortex.unipulse.appeal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "appeals")
public class Appeal {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private String priority;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private String building;

    @Column(name = "responsible_department", nullable = false)
    private String responsibleDepartment;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    protected Appeal() {
    }

    public Appeal(
            String message,
            String category,
            String priority,
            String status,
            String building,
            String responsibleDepartment
    ) {
        this.message = message;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.building = building;
        this.responsibleDepartment = responsibleDepartment;
        this.createdAt = LocalDateTime.now();
    }
}
