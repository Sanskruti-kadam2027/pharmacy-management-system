package com.pharmacy.controller;

import com.pharmacy.entity.Billing;
import com.pharmacy.entity.Medicine;
import com.pharmacy.service.MedicineService;
import com.pharmacy.repository.BillingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/billing")
public class BillingController {

    @Autowired
    private MedicineService service;

    @Autowired
    private BillingRepository billingRepo;

    private List<Medicine> billItems = new ArrayList<>();

    private String customerName = "";
    private String customerMobile = "";

    @GetMapping
    public String billingPage(Model model) {
        model.addAttribute("medicines", service.getAll());
        model.addAttribute("billItems", billItems);

        model.addAttribute("customerName", customerName);
        model.addAttribute("customerMobile", customerMobile);

        double total = billItems.stream()
                .mapToDouble(m -> m.getPrice() * m.getQuantity())
                .sum();

        model.addAttribute("grandTotal", total);

        return "billing";
    }

    @PostMapping("/saveCustomer")
    public String saveCustomer(@RequestParam String name,
                               @RequestParam String mobile) {

        customerName = name;
        customerMobile = mobile;

        return "redirect:/billing";
    }

    @PostMapping("/add")
    public String addToBill(@RequestParam("medicineId") Long id,
                            @RequestParam Integer qty) {

        Medicine m = service.getById(id);   // ✔ FIXED (Long)

        if (m != null) {
            Medicine item = new Medicine();
            item.setId(m.getId());
            item.setName(m.getName());
            item.setPrice(m.getPrice());
            item.setQuantity(qty);

            billItems.add(item);
        }

        return "redirect:/billing";
    }

    @GetMapping("/generate")
    public String generateBill(Model model) {

        double total = billItems.stream()
                .mapToDouble(m -> m.getPrice() * m.getQuantity())
                .sum();

        Billing bill = new Billing();
        bill.setCustomerName(customerName);
        bill.setMobile(customerMobile);
        bill.setTotalAmount(total);
        bill.setDate(LocalDate.now());

        billingRepo.save(bill);

        model.addAttribute("billItems", billItems);
        model.addAttribute("grandTotal", total);
        model.addAttribute("customerName", customerName);
        model.addAttribute("customerMobile", customerMobile);
        model.addAttribute("storeName", "Matoshree Medical");

        billItems = new ArrayList<>();

        return "bill_print";
    }
}
