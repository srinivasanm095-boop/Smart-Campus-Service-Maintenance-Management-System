package com.campus.maintenance.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="departments")
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long departmentId;
 @NotBlank private String departmentName;
 private String building; private Integer floor;
 public Department() {}
 public Long getDepartmentId(){return departmentId;} public void setDepartmentId(Long v){departmentId=v;}
 public String getDepartmentName(){return departmentName;} public void setDepartmentName(String v){departmentName=v;}
 public String getBuilding(){return building;} public void setBuilding(String v){building=v;}
 public Integer getFloor(){return floor;} public void setFloor(Integer v){floor=v;}
}
