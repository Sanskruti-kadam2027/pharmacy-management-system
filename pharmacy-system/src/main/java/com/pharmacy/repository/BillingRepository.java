package com.pharmacy.repository;

import com.pharmacy.entity.Billing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface BillingRepository extends JpaRepository<Billing, Long> {

    // helper to fetch bills in a date range
    List<Billing> findByDateBetween(LocalDate start, LocalDate end);

}
