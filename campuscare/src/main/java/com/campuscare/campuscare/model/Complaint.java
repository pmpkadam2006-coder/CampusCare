
package com.campuscare.campuscare.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "complaints")
public class Complaint {

    @Id
    private String id;

    private String title;
    private String description;
    private String department;
    private String status;
    private boolean studentVerified;
    private int supportCount = 0;
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;

    public Complaint() {
    }

    public Complaint(String title, String description, String department) {
        this.title = title;
        this.description = description;
        this.department = department;
        this.status = "PENDING";
        this.studentVerified = false;
        this.supportCount = 0;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDepartment() {
        return department;
    }

    public String getStatus() {
        return status;
    }

    public boolean isStudentVerified() {
        return studentVerified;
    }

    public int getSupportCount() {
        return supportCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setStudentVerified(boolean studentVerified) {
        this.studentVerified = studentVerified;
    }

    public void setSupportCount(int supportCount) {
        this.supportCount = supportCount;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}
