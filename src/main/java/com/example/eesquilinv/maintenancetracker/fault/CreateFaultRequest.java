package com.example.eesquilinv.maintenancetracker.fault;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record CreateFaultRequest(
        @NotBlank String tailNumber,
        @NotBlank String description,
        LocalDate deferralDueDate

) {
    public Fault toEntity() {
        Fault fault = new Fault();
        fault.setTailNumber(tailNumber);
        fault.setDescription(description);
        fault.setDeferralDueDate(deferralDueDate);
        return fault;
    }
}
