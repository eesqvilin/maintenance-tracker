package com.example.eesquilinv.maintenancetracker.fault;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/faults")
public class FaultController {

    private final FaultRepository faultRepository;

    public FaultController(FaultRepository faultRepository) {
        this.faultRepository = faultRepository;
    }

    @GetMapping
    public List<Fault> findAll() {
        return faultRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Fault create( @Valid @RequestBody CreateFaultRequest createFaultRequest) {
        return faultRepository.save(createFaultRequest.toEntity());
    }
// Warnings

    @GetMapping("/to-expire")
    public List<Fault> toExpire(@RequestParam(defaultValue = "3")int days) {
        LocalDate cutoffDate = LocalDate.now().plusDays(days);
        return faultRepository.findByDeferralDueDateLessThanEqual(cutoffDate);
    }

}

