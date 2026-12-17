package com.campus.maintenance.repository;
import com.campus.maintenance.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface DepartmentRepository extends JpaRepository<Department,Long> {
}
