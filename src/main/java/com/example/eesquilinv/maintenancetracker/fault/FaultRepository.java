package com.example.eesquilinv.maintenancetracker.fault;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FaultRepository extends JpaRepository<Fault, Long> {

    List<Fault> findByDeferralDueDateLessThanEqual(LocalDate deferralDueDate);

}
