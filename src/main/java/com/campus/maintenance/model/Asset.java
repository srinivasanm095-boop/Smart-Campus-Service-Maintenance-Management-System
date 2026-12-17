package com.campus.maintenance.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="assets", uniqueConstraints=@UniqueConstraint(columnNames="assetCode"))
public class Asset {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long assetId;
 @NotBlank private String assetName; @NotBlank private String assetCode; private String assetType;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="department_id") private Department department;
 private String location; private LocalDate purchaseDate;
 @Enumerated(EnumType.STRING) private AssetStatus assetStatus;
 public enum AssetStatus { ACTIVE, INACTIVE }
 public Asset() {}
 public Long getAssetId(){return assetId;} public void setAssetId(Long v){assetId=v;}
 public String getAssetName(){return assetName;} public void setAssetName(String v){assetName=v;}
 public String getAssetCode(){return assetCode;} public void setAssetCode(String v){assetCode=v;}
 public String getAssetType(){return assetType;} public void setAssetType(String v){assetType=v;}
 public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public LocalDate getPurchaseDate(){return purchaseDate;} public void setPurchaseDate(LocalDate v){purchaseDate=v;}
 public AssetStatus getAssetStatus(){return assetStatus;} public void setAssetStatus(AssetStatus v){assetStatus=v;}
}
