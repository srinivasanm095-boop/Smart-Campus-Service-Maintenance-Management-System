package com.campus.maintenance.repository;
import com.campus.maintenance.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface AssetRepository extends JpaRepository<Asset,Long> { List<Asset> findByDepartment_DepartmentId(Long id); List<Asset> findByAssetTypeIgnoreCase(String type); List<Asset> findByAssetStatus(Asset.AssetStatus status); boolean existsByDepartment_DepartmentId(Long id);
}
