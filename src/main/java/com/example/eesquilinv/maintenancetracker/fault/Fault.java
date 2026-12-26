package com.example.eesquilinv.maintenancetracker.fault;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDate;

@Entity
public class Fault {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tailNumber;
    private String description;

    @CreationTimestamp
    private Instant creationDate;
    private LocalDate deferralDueDate;

    public Fault() {
    }

    public Fault(Long id, String tailNumber, String description, Instant creationDate, LocalDate deferralDueDate) {
        this.id = id;
        this.tailNumber = tailNumber;
        this.description = description;
        this.creationDate = creationDate;
        this.deferralDueDate = deferralDueDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTailNumber() {
        return tailNumber;
    }

    public void setTailNumber(String tailNumber) {
        this.tailNumber = tailNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Instant getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Instant creationDate) {
        this.creationDate = creationDate;
    }

    public LocalDate getDeferralDueDate() {
        return deferralDueDate;
    }

    public void setDeferralDueDate(LocalDate deferralDueDate) {
        this.deferralDueDate = deferralDueDate;
    }
}


