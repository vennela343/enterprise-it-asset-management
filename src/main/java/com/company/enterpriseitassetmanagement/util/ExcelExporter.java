package com.company.enterpriseitassetmanagement.util;

import com.company.enterpriseitassetmanagement.entity.Asset;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

public class ExcelExporter {

    public static ByteArrayInputStream export(List<Asset> assets) {

        try (XSSFWorkbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Assets");

            Row header = sheet.createRow(0);

            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Asset Name");
            header.createCell(2).setCellValue("Asset Type");
            header.createCell(3).setCellValue("Serial Number");
            header.createCell(4).setCellValue("Assigned To");
            header.createCell(5).setCellValue("Status");
            header.createCell(6).setCellValue("Created At");
            header.createCell(7).setCellValue("Updated At");

            int rowIdx = 1;

            for (Asset asset : assets) {

                Row row = sheet.createRow(rowIdx++);

                row.createCell(0).setCellValue(asset.getId());
                row.createCell(1).setCellValue(asset.getAssetName());
                row.createCell(2).setCellValue(asset.getAssetType());
                row.createCell(3).setCellValue(asset.getSerialNumber());
                row.createCell(4).setCellValue(asset.getAssignedTo());
                row.createCell(5).setCellValue(asset.getStatus());

                row.createCell(6).setCellValue(
                        asset.getCreatedAt() == null ? "" : asset.getCreatedAt().toString());

                row.createCell(7).setCellValue(
                        asset.getUpdatedAt() == null ? "" : asset.getUpdatedAt().toString());
            }

            workbook.write(out);

            return new ByteArrayInputStream(out.toByteArray());

        } catch (Exception e) {
            throw new RuntimeException("Failed to export Excel", e);
        }
    }
}