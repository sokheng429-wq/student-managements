package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.EnrollmentDTO;
import com.example.studentmanagement.service.impl.EnrollmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/Payment")
public class PaymentController {

    private final EnrollmentService enrollmentService;

    public PaymentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    // 1. Path called from the Edit/Details button
    @GetMapping("/create/{id}")
    public String showCheckout(@PathVariable Long id, Model model) {
        EnrollmentDTO enrollment = enrollmentService.getEnrollmentById(id);
        model.addAttribute("enrollment", enrollment);
        return "payment"; 
    }

    // 2. Path called from the JavaScript inside payment.html
    @GetMapping("/qr-code")
    public String showQRCode(@RequestParam(required = false) String method, 
                             @RequestParam(required = false) Long id, Model model) {
        // Fetch enrollment again to show the fee and student name on the QR page
        if (id != null) {
            EnrollmentDTO enrollment = enrollmentService.getEnrollmentById(id);
            model.addAttribute("enrollment", enrollment);
        }
        model.addAttribute("selectedBank", method);
        return "QR"; 
    }

    // 3. Final path to handle successful payment and redirect to list
    @GetMapping("/success")
    public String paymentSuccess(RedirectAttributes ra) {
        // You can add logic here to update the enrollment status in the DB to "PAID"
        ra.addFlashAttribute("message", "Payment processed successfully! Enrollment is now active.");
        return "redirect:/Enroll/list";
    }
}