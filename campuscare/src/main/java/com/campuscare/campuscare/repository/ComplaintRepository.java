package com.campuscare.campuscare.repository;

import com.campuscare.campuscare.model.Complaint;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ComplaintRepository extends MongoRepository<Complaint, String> {

    List<Complaint> findByTitleIgnoreCase(String title);
long countByDepartmentIgnoreCase(String department);
List<Complaint> findByDepartmentIgnoreCase(String department);
}
