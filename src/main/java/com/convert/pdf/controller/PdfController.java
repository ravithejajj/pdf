package com.convert.pdf.controller;

import com.convert.pdf.service.PdfConverter;
import com.convert.pdf.service.PdfMergerService;
import com.convert.pdf.service.PdfWatermarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Files;
import java.nio.file.Path;

@RestController
@RequestMapping("/pdf")
public class PdfController {

    @Autowired
    private PdfConverter pdfConverter;

    @Autowired
    PdfMergerService pdfMergerService;

    @Autowired
    PdfWatermarkService pdfWatermarkService;

    @PostMapping("/htmlToPdf")
    public ResponseEntity<String> convertPdf()  throws Exception{
        try {
            String pdfFilePath= "PDFTool/output/htmlToPdfConvert.pdf";

            pdfConverter.convertHtmlToPdf(pdfFilePath);
            return ResponseEntity.ok("PDF generated successfully at: " + pdfFilePath);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error generating PDF: " + e.getMessage());
        }
    }
    @PostMapping("/merge")
    public ResponseEntity<String> mergePdfs() {
        try {
            // Paths to the PDF files to be merged
            String file1Path = "PDFTool/output/htmlToPdfConvert.pdf";
            String file2Path = "PDFTool/output/sample.pdf";
            String destinationPath = "PDFTool/output/mergedOutput.pdf";

            pdfMergerService.mergeTwoPdfs(file1Path, file2Path, destinationPath);
            return ResponseEntity.ok("PDFs merged successfully into: " + destinationPath);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error merging PDFs: " + e.getMessage());
        }
    }
    @PostMapping("/watermark")
    public ResponseEntity<String> addWatermark(@RequestParam String watermarkText) {
        try {
            String sourcePath = "PDFTool/output/sample.pdf";
            String destPath = "PDFTool/output/watermarkedOutput.pdf";

            pdfWatermarkService.addTextWatermark(sourcePath, destPath, watermarkText);
            return ResponseEntity.ok("Watermark added successfully. Check: " + destPath);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error adding watermark: " + e.getMessage());
        }
    }
}