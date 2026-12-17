package com.campus.maintenance.controller;
import com.campus.maintenance.model.*;
import com.campus.maintenance.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
@RestController @RequestMapping("/api/users")
public class UserController {
 private final UserRepository repo; private final DepartmentRepository departments;
 public UserController(UserRepository r,DepartmentRepository d){repo=r;departments=d;}
 @PostMapping public User create(@RequestBody User u){if(u.getDepartment()!=null)u.setDepartment(departments.findById(u.getDepartment().getDepartmentId()).orElseThrow(()->new NoSuchElementException("Department not found")));return repo.save(u);}
 @GetMapping public List<User> all(){return repo.findAll();}
 @GetMapping("/{id}") public User one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("User not found"));}
 @PutMapping("/{id}") public User update(@PathVariable Long id,@RequestBody User u){User x=one(id);x.setName(u.getName());x.setEmail(u.getEmail());if(u.getPassword()!=null&&!u.getPassword().isBlank())x.setPassword(u.getPassword());x.setPhone(u.getPhone());x.setRole(u.getRole());if(u.getDepartment()!=null)x.setDepartment(departments.findById(u.getDepartment().getDepartmentId()).orElseThrow(()->new NoSuchElementException("Department not found")));return repo.save(x);}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){one(id);repo.deleteById(id);return ResponseEntity.noContent().build();}
 @GetMapping("/role/{role}") public List<User> role(@PathVariable User.Role role){return repo.findByRole(role);}
 @GetMapping("/department/{id}") public List<User> department(@PathVariable Long id){return repo.findByDepartment_DepartmentId(id);}
}
