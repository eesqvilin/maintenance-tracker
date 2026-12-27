package com.example.eesquilinv.maintenancetracker.fault;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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


}

