package com.company.enterpriseitassetmanagement.controller;

import com.company.enterpriseitassetmanagement.entity.Asset;
import com.company.enterpriseitassetmanagement.service.AssetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import java.util.Map;
import java.util.List;
import com.company.enterpriseitassetmanagement.util.ExcelExporter;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.company.enterpriseitassetmanagement.util.PdfExporter;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/assets")
public class AssetController {

    @Autowired
    private AssetService assetService;

    @GetMapping
    public List<Asset> getAllAssets() {
        return assetService.getAllAssets();
    }

    @PostMapping
    public Asset addAsset(@Valid @RequestBody Asset asset) {

        System.out.println("========== Asset Received ==========");
        System.out.println("Asset Name    : " + asset.getAssetName());
        System.out.println("Asset Type    : " + asset.getAssetType());
        System.out.println("Serial Number : " + asset.getSerialNumber());
        System.out.println("Assigned To   : " + asset.getAssignedTo());
        System.out.println("Status        : " + asset.getStatus());
        System.out.println("===================================");

        return assetService.saveAsset(asset);
    }
    @PutMapping("/{id}")
    public Asset updateAsset(@PathVariable Long id,
                             @RequestBody Asset asset) {

        return assetService.updateAsset(id, asset);
    }
    @DeleteMapping("/{id}")
    public String deleteAsset(@PathVariable Long id) {
        assetService.deleteAsset(id);
        return "Asset deleted successfully";
    }
    @GetMapping("/search/name")
    public List<Asset> searchByName(@RequestParam String assetName) {
        return assetService.searchByName(assetName);
    }

    @GetMapping("/search/type")
    public List<Asset> searchByType(@RequestParam String assetType) {
        return assetService.searchByType(assetType);
    }

    @GetMapping("/search/serial")
    public List<Asset> searchBySerial(@RequestParam String serialNumber) {
        return assetService.searchBySerialNumber(serialNumber);
    }
    @GetMapping("/page")
    public Page<Asset> getAssets(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "assetName") String sortBy) {

        return assetService.getAssets(page, size, sortBy);
    }

    @GetMapping("/dashboard")
    public Map<String, Long> getDashboardStats() {
        return assetService.getDashboardStats();
    }
    @GetMapping("/export/excel")
    public ResponseEntity<InputStreamResource> exportToExcel() {

        ByteArrayInputStream in =
                ExcelExporter.export(assetService.getAllAssets());

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=assets.xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(in));

    }
    @GetMapping("/export/pdf")
    public void exportToPdf(HttpServletResponse response) throws IOException {
        System.out.println("PDF Export API Called");
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
                "attachment; filename=assets.pdf");

        PdfExporter.export(assetService.getAllAssets(), response);
    }
    @PostMapping("/upload/{id}")
    public Asset uploadFile(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) throws IOException {

        return assetService.uploadFile(id, file);
    }
    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable String fileName) throws IOException {

        Path path = Paths.get("uploads")
                .toAbsolutePath()
                .resolve(fileName);

        Resource resource = new UrlResource(path.toUri());

        if (!resource.exists()) {
            throw new RuntimeException("File not found");
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
    @GetMapping("/download/id/{id}")
    public ResponseEntity<Resource> downloadFileById(@PathVariable Long id)
            throws IOException {

        Resource resource = assetService.downloadFile(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}
