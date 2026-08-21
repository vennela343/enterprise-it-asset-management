package com.company.enterpriseitassetmanagement.service;

import com.company.enterpriseitassetmanagement.entity.Asset;
import com.company.enterpriseitassetmanagement.repository.AssetRepository;
import com.company.enterpriseitassetmanagement.history.AssignmentHistory;
import com.company.enterpriseitassetmanagement.history.AssignmentHistoryService;
import com.company.enterpriseitassetmanagement.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.core.io.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AssetService {

    private static final Logger log =
            LoggerFactory.getLogger(AssetService.class);

    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private AssignmentHistoryService historyService;

    @Autowired
    private EmailService emailService;
    @Autowired
    private AuditLogService auditLogService;
    @Autowired
    private FileStorageService fileStorageService;

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Asset saveAsset(Asset asset) {

        Asset savedAsset = assetRepository.save(asset);

        AssignmentHistory history = new AssignmentHistory();
        history.setAssetName(savedAsset.getAssetName());
        history.setAssignedTo(savedAsset.getAssignedTo());
        history.setStatus(savedAsset.getStatus());
        history.setAssignedDate(LocalDateTime.now());

        historyService.saveHistory(history);

// Send Email
        emailService.sendAssetAssignedMail(
                savedAsset.getAssignedTo(),
                savedAsset.getAssetName(),
                savedAsset.getAssetType(),
                savedAsset.getSerialNumber(),
                savedAsset.getStatus()
        );
        auditLogService.logAction(
                "admin",
                "CREATED",
                savedAsset.getAssetName()
        );

        return savedAsset;
    }

    public Asset updateAsset(Long id, Asset assetDetails) {

        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        asset.setAssetName(assetDetails.getAssetName());
        asset.setAssetType(assetDetails.getAssetType());
        asset.setSerialNumber(assetDetails.getSerialNumber());
        asset.setAssignedTo(assetDetails.getAssignedTo());
        asset.setStatus(assetDetails.getStatus());

        Asset updatedAsset = assetRepository.save(asset);
        log.info("Asset Updated : {}", updatedAsset.getAssetName());
        AssignmentHistory history = new AssignmentHistory();
        history.setAssetName(updatedAsset.getAssetName());
        history.setAssignedTo(updatedAsset.getAssignedTo());
        history.setStatus(updatedAsset.getStatus());
        history.setAssignedDate(LocalDateTime.now());

        historyService.saveHistory(history);
        auditLogService.logAction(
                "admin",
                "UPDATED",
                updatedAsset.getAssetName()
        );

        return updatedAsset;
    }

    public void deleteAsset(Long id) {
        log.info("Deleting Asset with ID {}", id);
        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        String assetName = asset.getAssetName();

        // Audit Log
        auditLogService.logAction(
                "admin",
                "DELETED",
                assetName
        );

        assetRepository.deleteById(id);

        log.info("Asset Deleted Successfully");
    }

    public List<Asset> searchByName(String assetName) {
        return assetRepository.findByAssetNameContaining(assetName);
    }

    public List<Asset> searchByType(String assetType) {
        return assetRepository.findByAssetType(assetType);
    }

    public List<Asset> searchBySerialNumber(String serialNumber) {
        return assetRepository.findBySerialNumber(serialNumber);
    }

    public Page<Asset> getAssets(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        return assetRepository.findAll(pageable);
    }

    public Map<String, Long> getDashboardStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("Total Assets", assetRepository.count());
        stats.put("Assigned Assets", assetRepository.countByStatus("Assigned"));
        stats.put("Available Assets", assetRepository.countByStatus("Available"));

        return stats;
    }
    public Asset uploadFile(Long id, MultipartFile file) throws IOException {

        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        String fileName = fileStorageService.storeFile(file);

        log.info("File Uploaded : {}", fileName);

        asset.setFileName(fileName);

        log.info("File linked with Asset ID {}", id);

        Asset updatedAsset = assetRepository.save(asset);

        // Audit Log
        auditLogService.logAction(
                "admin",
                "FILE_UPLOADED",
                updatedAsset.getAssetName()
        );

        return updatedAsset;
    }
    public Resource downloadFile(Long id) throws IOException {

        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Asset not found with ID {}", id);
                    return new RuntimeException("Asset not found");
                });

        Resource resource = fileStorageService.loadFile(asset.getFileName());

        // Audit Log
        auditLogService.logAction(
                "admin",
                "FILE_DOWNLOADED",
                asset.getAssetName()
        );

        log.info("File Downloaded : {}", asset.getFileName());

        return resource;
    }

}