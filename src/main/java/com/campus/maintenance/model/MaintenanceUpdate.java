package com.campus.maintenance.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="maintenance_updates")
public class MaintenanceUpdate {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long updateId;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="request_id") private ServiceRequest request;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="technician_id") private User technician;
 @Column(columnDefinition="TEXT") private String updateDescription;
 @Enumerated(EnumType.STRING) private ServiceRequest.RequestStatus updatedStatus;
 private LocalDateTime updatedAt;
 public MaintenanceUpdate() {}
 @PrePersist void created(){if(updatedAt==null)updatedAt=LocalDateTime.now();}
 public Long getUpdateId(){return updateId;} public void setUpdateId(Long v){updateId=v;}
 public ServiceRequest getRequest(){return request;} public void setRequest(ServiceRequest v){request=v;}
 public User getTechnician(){return technician;} public void setTechnician(User v){technician=v;}
 public String getUpdateDescription(){return updateDescription;} public void setUpdateDescription(String v){updateDescription=v;}
 public ServiceRequest.RequestStatus getUpdatedStatus(){return updatedStatus;} public void setUpdatedStatus(ServiceRequest.RequestStatus v){updatedStatus=v;}
 public LocalDateTime getUpdatedAt(){return updatedAt;} public void setUpdatedAt(LocalDateTime v){updatedAt=v;}
}
