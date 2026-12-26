package com.example.eesquilinv.maintenancetracker.fault;

import jakarta.validation.constraints.NotBlank;

public record CreateFaultRequest(
        @NotBlank String tailNumber,
        @NotBlank String description

) {
    public Fault toEntity() {
        Fault fault = new Fault();
        fault.setTailNumber(tailNumber);
        fault.setDescription(description);
        return fault;
    }
}
