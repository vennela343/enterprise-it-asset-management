package com.company.enterpriseitassetmanagement.repository;

import com.company.enterpriseitassetmanagement.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;


public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByAssetNameContaining(String assetName);

    List<Asset> findByAssetType(String assetType);
    long countByStatus(String status);

    long countByAssetType(String assetType);
    List<Asset> findBySerialNumber(String serialNumber);


}