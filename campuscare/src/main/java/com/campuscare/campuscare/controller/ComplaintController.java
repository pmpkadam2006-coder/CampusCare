
package com.campuscare.campuscare.controller;

import com.campuscare.campuscare.model.Complaint;
import com.campuscare.campuscare.repository.ComplaintRepository;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*")
public class ComplaintController {

    private final ComplaintRepository repository;

    public ComplaintController(ComplaintRepository repository) {
        this.repository = repository;
    }

    // Submit a new complaint
    @PostMapping
    public Complaint submitComplaint(@RequestBody Complaint complaint) {

        complaint.setStatus("PENDING");
        complaint.setStudentVerified(false);
        complaint.setSupportCount(0);
        complaint.setCreatedAt(LocalDateTime.now());

        return repository.save(complaint);
    }

    // View all complaints
    @GetMapping
    public List<Complaint> getAllComplaints() {
        return repository.findAll();
    }

    // View complaint by ID
    @GetMapping("/{id}")
    public Complaint getComplaintById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }

    // Update complaint status
    @PutMapping("/{id}/status")
    public Complaint updateStatus(
            @PathVariable String id,
            @RequestParam String status) {

        Complaint complaint = repository.findById(id).orElse(null);

        if (complaint == null) {
            return null;
        }

        complaint.setStatus(status);

        if ("RESOLVED".equalsIgnoreCase(status)) {
            complaint.setResolvedAt(LocalDateTime.now());
        }

        return repository.save(complaint);
    }

    // Student verifies complaint resolution
    @PutMapping("/{id}/verify")
    public Complaint verifyComplaint(@PathVariable String id) {

        Complaint complaint = repository.findById(id).orElse(null);

        if (complaint == null) {
            return null;
        }

        complaint.setStudentVerified(true);
        complaint.setStatus("RESOLVED");
        complaint.setResolvedAt(LocalDateTime.now());

        return repository.save(complaint);
    }

    // Support an existing complaint
    @PutMapping("/{id}/support")
    public Complaint supportComplaint(@PathVariable String id) {

        Complaint complaint = repository.findById(id).orElse(null);

        if (complaint == null) {
            return null;
        }

        complaint.setSupportCount(complaint.getSupportCount() + 1);

        return repository.save(complaint);
    }

    // Check for duplicate complaints
    @GetMapping("/duplicates")
    public List<Complaint> checkDuplicates(@RequestParam String title) {
        return repository.findByTitleIgnoreCase(title);
    }

    // Check recurring complaints by department
    @GetMapping("/recurring/{department}")
    public String checkRecurringIssues(@PathVariable String department) {

        long count = repository.countByDepartmentIgnoreCase(department);

        if (count >= 3) {
            return "Recurring issue alert! " + count +
                    " complaints reported to " + department +
                    ". Consider permanent maintenance or replacement.";
        }

        return "No recurring issue alert. Total complaints: " + count;
    }

    // Department scorecard
    @GetMapping("/scorecard/{department}")
    public String departmentScorecard(@PathVariable String department) {

        List<Complaint> complaints =
                repository.findByDepartmentIgnoreCase(department);

        long total = complaints.size();

        long pending = complaints.stream()
                .filter(c -> "PENDING".equalsIgnoreCase(c.getStatus()))
                .count();

        double averageHours = complaints.stream()
                .filter(c -> c.getResolvedAt() != null
                        && c.getCreatedAt() != null)
                .mapToLong(c -> Duration.between(
                        c.getCreatedAt(), c.getResolvedAt()).toHours())
                .average()
                .orElse(0);

        return "Department: " + department +
                "\nTotal Complaints: " + total +
                "\nPending Complaints: " + pending +
                "\nAverage Resolution Time: " + averageHours + " hours";
    }
}
