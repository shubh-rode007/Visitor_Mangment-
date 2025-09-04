package com.example.VisitorMangment4.controller;


// src/main/java/com/example/visitor/controller/VisitorController.java
import com.example.VisitorMangment4.model.Visitor;
import com.example.VisitorMangment4.service.VisitorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/visitors")
public class VisitorController {

    @Autowired
    private VisitorService visitorService;

    // Show all visitors
    @GetMapping
    public String listVisitors(Model model) {
        model.addAttribute("visitors", visitorService.getAllVisitors());
        return "visitors"; // Thymeleaf template
    }

    

    // Show form to register a new visitor
    @GetMapping("/new")
    public String showVisitorForm(Model model) {
        model.addAttribute("visitor", new Visitor());
        return "visitor-form"; // Thymeleaf template
    }

    // Save a new visitor (validated)
    @PostMapping
    public String saveVisitor(@Valid @ModelAttribute Visitor visitor, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "visitor-form"; // Return to form if validation fails
        }
        visitorService.registerVisitor(visitor);
        return "redirect:/visitors";
    }

    // Approve a visitor request
    @PostMapping("/approve/{id}")
    public String approveVisitor(@PathVariable String id) {
        visitorService.updateStatus(id, "APPROVED");
        return "redirect:/visitors";
    }

    // Deny a visitor request
    @PostMapping("/deny/{id}")
    public String denyVisitor(@PathVariable String id) {
        visitorService.updateStatus(id, "DENIED");
        return "redirect:/visitors";
    }

    // GET endpoints to support approval links from email
    @GetMapping("/approve/{id}")
    public String approveVisitorLink(@PathVariable String id) {
        visitorService.updateStatus(id, "APPROVED");
        return "redirect:/visitors";
    }

    @GetMapping("/deny/{id}")
    public String denyVisitorLink(@PathVariable String id) {
        visitorService.updateStatus(id, "DENIED");
        return "redirect:/visitors";
    }

    // Check out a visitor
    @PostMapping("/checkout/{id}")
    public String checkOutVisitor(@PathVariable String id) {
        visitorService.checkOutVisitor(id);
        return "redirect:/visitors";
    }
    

    // Delete a visitor
    @PostMapping("/delete/{id}")
    public String deleteVisitor(@PathVariable String id) {
        visitorService.deleteVisitor(id);
        return "redirect:/visitors";
    }
}