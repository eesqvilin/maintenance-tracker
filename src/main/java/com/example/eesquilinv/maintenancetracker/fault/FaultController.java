package com.example.eesquilinv.maintenancetracker.fault;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/faults")
public class FaultController {

    @Autowired
    FaultRepository faultRepository;

    @GetMapping
    public List<Fault> findAll() {
        return faultRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Fault create(@RequestBody Fault fault) {
        return faultRepository.save(fault);
    }


}

