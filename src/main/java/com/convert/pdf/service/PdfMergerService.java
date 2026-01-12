package com.convert.pdf.service;

import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.apache.pdfbox.io.IOUtils;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class PdfMergerService {

    /**
     * Merges two PDF files into one.
     * @param file1Path Path to the first PDF
     * @param file2Path Path to the second PDF
     * @param destinationPath Where the merged PDF will be saved
     */
    public void mergeTwoPdfs(String file1Path, String file2Path, String destinationPath) throws IOException {
        PDFMergerUtility merger = new PDFMergerUtility();
        
        // Add the source files
        merger.addSource(new File(file1Path));
        merger.addSource(new File(file2Path));
        
        // Set the destination path
        merger.setDestinationFileName(destinationPath);
        
        // Perform the merge
        // Note: PDFBox 3.x uses MemoryUsageSetting to manage memory during merge
        merger.mergeDocuments(null);
        
        System.out.println("PDFs merged successfully into: " + destinationPath);
    }
}