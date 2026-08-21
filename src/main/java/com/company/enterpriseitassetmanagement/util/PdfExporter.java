package com.company.enterpriseitassetmanagement.util;

import com.company.enterpriseitassetmanagement.entity.Asset;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class PdfExporter {

    public static void export(List<Asset> assets,
                              HttpServletResponse response) throws IOException {

        Document document = new Document(PageSize.A4);

        try {
            PdfWriter.getInstance(document, response.getOutputStream());

            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("Enterprise IT Asset Report", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(6);
            table.setWidthPercentage(100);

            table.addCell("ID");
            table.addCell("Asset Name");
            table.addCell("Asset Type");
            table.addCell("Serial Number");
            table.addCell("Assigned To");
            table.addCell("Status");

            for (Asset asset : assets) {

                table.addCell(String.valueOf(asset.getId()));
                table.addCell(asset.getAssetName());
                table.addCell(asset.getAssetType());
                table.addCell(asset.getSerialNumber());
                table.addCell(asset.getAssignedTo());
                table.addCell(asset.getStatus());
            }

            document.add(table);

        } catch (DocumentException e) {
            throw new IOException(e);
        } finally {
            document.close();
        }
    }
}