package com.campus.maintenance.controller;
import com.campus.maintenance.model.*;
import com.campus.maintenance.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
@RestController @RequestMapping("/api/maintenance-updates")
public class MaintenanceUpdateController {
 private final MaintenanceUpdateRepository repo; private final ServiceRequestRepository requests; private final UserRepository users;
 public MaintenanceUpdateController(MaintenanceUpdateRepository r,ServiceRequestRepository s,UserRepository u){repo=r;requests=s;users=u;}
 private MaintenanceUpdate one(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Update not found"));}
 @PostMapping public MaintenanceUpdate create(@RequestBody MaintenanceUpdate m){ServiceRequest r=requests.findById(m.getRequest().getRequestId()).orElseThrow(()->new NoSuchElementException("Request not found"));User t=users.findById(m.getTechnician().getUserId()).orElseThrow(()->new NoSuchElementException("Technician not found"));if(t.getRole()!=User.Role.TECHNICIAN)throw new IllegalArgumentException("User is not a technician");if(r.getTechnician()==null||!r.getTechnician().getUserId().equals(t.getUserId()))throw new IllegalArgumentException("Technician is not assigned to this request");m.setRequest(r);m.setTechnician(t);if(m.getUpdatedStatus()!=null)r.setStatus(m.getUpdatedStatus());requests.save(r);return repo.save(m);}
 @GetMapping public List<MaintenanceUpdate> all(){return repo.findAll();}
 @GetMapping("/{id}") public MaintenanceUpdate get(@PathVariable Long id){return one(id);}
 @PutMapping("/{id}") public MaintenanceUpdate update(@PathVariable Long id,@RequestBody MaintenanceUpdate m){MaintenanceUpdate x=one(id);x.setUpdateDescription(m.getUpdateDescription());return repo.save(x);}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){one(id);repo.deleteById(id);return ResponseEntity.noContent().build();}
 @GetMapping("/request/{requestId}") public List<MaintenanceUpdate> history(@PathVariable Long requestId){return repo.findByRequest_RequestId(requestId);}
}
