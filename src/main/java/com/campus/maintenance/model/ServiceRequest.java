package com.campus.maintenance.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="service_requests")
public class ServiceRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long requestId;
 @NotBlank private String title; @Column(columnDefinition="TEXT") private String description;
 @Enumerated(EnumType.STRING) private Priority priority;
 @Enumerated(EnumType.STRING) private RequestStatus status;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="user_id") private User user;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="asset_id") private Asset asset;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="technician_id") private User technician;
 private LocalDateTime createdAt; private LocalDateTime resolvedAt;
 public enum Priority { LOW, MEDIUM, HIGH }
 public enum RequestStatus { OPEN, ASSIGNED, IN_PROGRESS, RESOLVED, CLOSED }
 public ServiceRequest() {}
 @PrePersist void created(){if(createdAt==null)createdAt=LocalDateTime.now();if(status==null)status=RequestStatus.OPEN;}
 public Long getRequestId(){return requestId;} public void setRequestId(Long v){requestId=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public Priority getPriority(){return priority;} public void setPriority(Priority v){priority=v;}
 public RequestStatus getStatus(){return status;} public void setStatus(RequestStatus v){status=v;}
 public User getUser(){return user;} public void setUser(User v){user=v;}
 public Asset getAsset(){return asset;} public void setAsset(Asset v){asset=v;}
 public User getTechnician(){return technician;} public void setTechnician(User v){technician=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
 public LocalDateTime getResolvedAt(){return resolvedAt;} public void setResolvedAt(LocalDateTime v){resolvedAt=v;}
}
