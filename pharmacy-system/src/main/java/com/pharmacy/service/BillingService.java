package com.pharmacy.service;

import com.pharmacy.entity.Billing;
import com.pharmacy.repository.BillingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BillingService {

    private final BillingRepository billingRepository;

    public Billing saveBill(Billing bill) {
        return billingRepository.save(bill);
    }

    public List<Billing> getAllBills() {
        return billingRepository.findAll();
    }
}
