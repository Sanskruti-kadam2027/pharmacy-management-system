package com.pharmacy.controller;

import com.pharmacy.entity.Billing;
import com.pharmacy.repository.BillingRepository;
import com.pharmacy.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ReportController {

    @Autowired
    private BillingRepository billingRepo;

    @Autowired
    private MedicineRepository medicineRepo;

    @GetMapping("/reports")
    public String reportsPage(Model model) {

        // Current Month
        YearMonth thisMonth = YearMonth.now();
        LocalDate monthStart = thisMonth.atDay(1);
        LocalDate monthEnd = thisMonth.atEndOfMonth();

        // Fetch bills of this month
        List<Billing> thisMonthBills = billingRepo.findAll()
                .stream()
                .filter(b -> b.getDate() != null &&
                        !(b.getDate().isBefore(monthStart) || b.getDate().isAfter(monthEnd)))
                .toList();

        // Total Monthly Sales
        double totalSalesThisMonth = thisMonthBills.stream()
                .mapToDouble(Billing::getTotalAmount)   // 🔥 uses getter we fixed
                .sum();

        // Total Orders
        long totalOrders = billingRepo.count();

        // Low Stock Medicines
        long lowStockCount = medicineRepo.findAll()
                .stream()
                .filter(m -> m.getQuantity() <= 5)
                .count();

        // Graph Labels - Last 6 months
        List<String> labels = new ArrayList<>();
        List<Double> values = new ArrayList<>();

        for (int i = 5; i >= 0; i--) {
            YearMonth month = YearMonth.now().minusMonths(i);
            String label = month.getMonth().name().substring(0, 3) + " " + month.getYear();
            labels.add(label);

            LocalDate start = month.atDay(1);
            LocalDate end = month.atEndOfMonth();

            double total = billingRepo.findAll()
                    .stream()
                    .filter(b -> b.getDate() != null &&
                            !(b.getDate().isBefore(start) || b.getDate().isAfter(end)))
                    .mapToDouble(Billing::getTotalAmount)
                    .sum();

            values.add(total);
        }

        // Send to UI
        model.addAttribute("totalSales", totalSalesThisMonth);
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("lowStock", lowStockCount);
        model.addAttribute("labels", labels);
        model.addAttribute("values", values);

        return "reports";  // reports.html
    }
}
