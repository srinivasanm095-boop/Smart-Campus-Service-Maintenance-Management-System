package com.campus.maintenance.repository;
import com.campus.maintenance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface UserRepository extends JpaRepository<User,Long> { List<User> findByRole(User.Role role); List<User> findByDepartment_DepartmentId(Long id);
}
