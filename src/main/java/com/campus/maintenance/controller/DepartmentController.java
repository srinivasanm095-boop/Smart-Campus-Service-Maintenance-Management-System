package com.campus.maintenance.controller;
import com.campus.maintenance.model.*;
import com.campus.maintenance.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
@RestController @RequestMapping("/api/departments")
public class DepartmentController {
 private final DepartmentRepository repo; private final AssetRepository assets;
 public DepartmentController(DepartmentRepository r, AssetRepository a){repo=r;assets=a;}
 @PostMapping public Department create(@RequestBody Department d){return repo.save(d);}
 @GetMapping public List<Department> all(){return repo.findAll();}
 @GetMapping("/{id}") public Department one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Department not found"));}
 @PutMapping("/{id}") public Department update(@PathVariable Long id,@RequestBody Department d){Department x=one(id);x.setDepartmentName(d.getDepartmentName());x.setBuilding(d.getBuilding());x.setFloor(d.getFloor());return repo.save(x);}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){one(id);if(assets.existsByDepartment_DepartmentId(id))throw new IllegalArgumentException("Cannot delete department with existing assets");repo.deleteById(id);return ResponseEntity.noContent().build();}
}
