package com.campus.maintenance.controller;
import com.campus.maintenance.model.*;
import com.campus.maintenance.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
@RestController @RequestMapping("/api/requests")
public class RequestController {
 private final ServiceRequestRepository repo; private final UserRepository users; private final AssetRepository assets;
 public RequestController(ServiceRequestRepository r,UserRepository u,AssetRepository a){repo=r;users=u;assets=a;}
 private ServiceRequest one(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Request not found"));}
 @PostMapping public ServiceRequest create(@RequestBody ServiceRequest r){
  User creator=users.findById(r.getUser().getUserId()).orElseThrow(()->new NoSuchElementException("User not found"));
  Asset asset=assets.findById(r.getAsset().getAssetId()).orElseThrow(()->new NoSuchElementException("Asset not found"));
  if(asset.getAssetStatus()!=Asset.AssetStatus.ACTIVE)throw new IllegalArgumentException("Only active assets can receive requests");
  r.setUser(creator);r.setAsset(asset);r.setTechnician(null);r.setStatus(ServiceRequest.RequestStatus.OPEN);return repo.save(r);
 }
 @GetMapping public List<ServiceRequest> all(){return repo.findAll();}
 @GetMapping("/{id}") public ServiceRequest get(@PathVariable Long id){return one(id);}
 @PutMapping("/{id}") public ServiceRequest update(@PathVariable Long id,@RequestBody ServiceRequest r){ServiceRequest x=one(id);x.setTitle(r.getTitle());x.setDescription(r.getDescription());x.setPriority(r.getPriority());return repo.save(x);}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){one(id);repo.deleteById(id);return ResponseEntity.noContent().build();}
 @GetMapping("/user/{userId}") public List<ServiceRequest> user(@PathVariable Long userId){return repo.findByUser_UserId(userId);}
 @GetMapping("/status/{status}") public List<ServiceRequest> status(@PathVariable ServiceRequest.RequestStatus status){return repo.findByStatus(status);}
 @GetMapping("/priority/{priority}") public List<ServiceRequest> priority(@PathVariable ServiceRequest.Priority priority){return repo.findByPriority(priority);}
 @PutMapping("/{id}/assign/{technicianId}") public ServiceRequest assign(@PathVariable Long id,@PathVariable Long technicianId){ServiceRequest r=one(id);User t=users.findById(technicianId).orElseThrow(()->new NoSuchElementException("Technician not found"));if(t.getRole()!=User.Role.TECHNICIAN)throw new IllegalArgumentException("Assigned user must have TECHNICIAN role");if(r.getStatus()==ServiceRequest.RequestStatus.CLOSED)throw new IllegalArgumentException("Closed request cannot be assigned");r.setTechnician(t);r.setStatus(ServiceRequest.RequestStatus.ASSIGNED);return repo.save(r);}
 @PutMapping("/{id}/status/{status}") public ServiceRequest changeStatus(@PathVariable Long id,@PathVariable ServiceRequest.RequestStatus status){ServiceRequest r=one(id);ServiceRequest.RequestStatus old=r.getStatus();boolean valid=(old==ServiceRequest.RequestStatus.OPEN&&status==ServiceRequest.RequestStatus.ASSIGNED)||(old==ServiceRequest.RequestStatus.ASSIGNED&&status==ServiceRequest.RequestStatus.IN_PROGRESS)||(old==ServiceRequest.RequestStatus.IN_PROGRESS&&status==ServiceRequest.RequestStatus.RESOLVED)||(old==ServiceRequest.RequestStatus.RESOLVED&&status==ServiceRequest.RequestStatus.CLOSED);if(!valid)throw new IllegalArgumentException("Invalid status transition: "+old+" -> "+status);r.setStatus(status);if(status==ServiceRequest.RequestStatus.RESOLVED)r.setResolvedAt(java.time.LocalDateTime.now());return repo.save(r);}
}
