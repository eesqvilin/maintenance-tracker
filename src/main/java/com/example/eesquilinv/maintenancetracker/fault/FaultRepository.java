package com.example.eesquilinv.maintenancetracker.fault;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.time.LocalDate;

@Repository
public interface FaultRepository extends JpaRepository<Fault, Long> {

    List<Fault> findByDeferralDueDateLessThanEqual(LocalDate deferralDueDate);

}
