package com.convert.pdf.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.util.Matrix;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class PdfWatermarkService {

    public void addTextWatermark(String sourcePath, String destPath, String watermarkText) throws IOException {
        File inputFile = new File(sourcePath);
        
        // 1. Load the document
        try (PDDocument document = Loader.loadPDF(inputFile)) {
            PDType1Font font = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);


            for (PDPage page : document.getPages()) {

                try (PDPageContentStream contentStream = new PDPageContentStream(
                        document, page, PDPageContentStream.AppendMode.APPEND, true, true)) {

                    PDExtendedGraphicsState graphicsState = new PDExtendedGraphicsState();
                    graphicsState.setNonStrokingAlphaConstant(0.3f); // 30% opacity
                    contentStream.setGraphicsStateParameters(graphicsState);

                    contentStream.beginText();
                    contentStream.setFont(font, 60);
                    contentStream.setNonStrokingColor(0.59f, 0.59f, 0.59f);


                    contentStream.setTextMatrix(Matrix.getRotateInstance(Math.toRadians(45), 200, 250));
                    contentStream.showText(watermarkText);
                    contentStream.endText();
                }
            }
            document.save(destPath);
        }
    }
}