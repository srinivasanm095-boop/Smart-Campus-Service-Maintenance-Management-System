package com.campus.maintenance.repository;
import com.campus.maintenance.model.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ServiceRequestRepository extends JpaRepository<ServiceRequest,Long> { List<ServiceRequest> findByUser_UserId(Long id); List<ServiceRequest> findByStatus(ServiceRequest.RequestStatus status); List<ServiceRequest> findByPriority(ServiceRequest.Priority priority);
}
