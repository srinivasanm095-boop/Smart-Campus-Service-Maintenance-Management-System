package com.campus.maintenance.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="users", uniqueConstraints=@UniqueConstraint(columnNames="email"))
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long userId;
 @NotBlank private String name; @Email @NotBlank private String email; @NotBlank private String password;
 private String phone;
 @Enumerated(EnumType.STRING) private Role role;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="department_id") private Department department;
 public enum Role { ADMIN, STUDENT, FACULTY, TECHNICIAN }
 public User() {}
 public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public Role getRole(){return role;} public void setRole(Role v){role=v;}
 public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;}
}
