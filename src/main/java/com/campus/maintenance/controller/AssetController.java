package com.campus.maintenance.controller;
import com.campus.maintenance.model.*;
import com.campus.maintenance.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
@RestController @RequestMapping("/api/assets")
public class AssetController {
 private final AssetRepository repo; private final DepartmentRepository departments;
 public AssetController(AssetRepository r,DepartmentRepository d){repo=r;departments=d;}
 @PostMapping public Asset create(@RequestBody Asset a){a.setDepartment(departments.findById(a.getDepartment().getDepartmentId()).orElseThrow(()->new NoSuchElementException("Department not found")));return repo.save(a);}
 @GetMapping public List<Asset> all(){return repo.findAll();}
 @GetMapping("/{id}") public Asset one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Asset not found"));}
 @PutMapping("/{id}") public Asset update(@PathVariable Long id,@RequestBody Asset a){Asset x=one(id);x.setAssetName(a.getAssetName());x.setAssetCode(a.getAssetCode());x.setAssetType(a.getAssetType());x.setLocation(a.getLocation());x.setPurchaseDate(a.getPurchaseDate());x.setAssetStatus(a.getAssetStatus());if(a.getDepartment()!=null)x.setDepartment(departments.findById(a.getDepartment().getDepartmentId()).orElseThrow(()->new NoSuchElementException("Department not found")));return repo.save(x);}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){one(id);repo.deleteById(id);return ResponseEntity.noContent().build();}
 @GetMapping("/department/{id}") public List<Asset> department(@PathVariable Long id){return repo.findByDepartment_DepartmentId(id);}
 @GetMapping("/type/{type}") public List<Asset> type(@PathVariable String type){return repo.findByAssetTypeIgnoreCase(type);}
 @GetMapping("/status/{status}") public List<Asset> status(@PathVariable Asset.AssetStatus status){return repo.findByAssetStatus(status);}
}
