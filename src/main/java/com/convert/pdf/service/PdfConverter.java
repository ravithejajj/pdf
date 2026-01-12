package com.convert.pdf.service;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.Margin;
import com.microsoft.playwright.options.WaitUntilState;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.nio.file.Paths;

@Service
public class PdfConverter {

    public void convertHtmlToPdf(String pdfFilePath) throws Exception {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(true)
            );

            BrowserContext context = browser.newContext(
                    new Browser.NewContextOptions()
                            .setViewportSize(1240, 1754) // A4 @ 96 DPI
            );

            Page page = context.newPage();

            // Load HTML from classpath
            ClassPathResource resource = new ClassPathResource("WelcomeEmail.html");
            String htmlPath = Paths.get(resource.getURI())
                    .toAbsolutePath()
                    .toUri()
                    .toString();

            page.navigate(htmlPath,
                    new Page.NavigateOptions().setWaitUntil(WaitUntilState.NETWORKIDLE)
            );

            // 🔥 FORCE full-page CSS (MOST IMPORTANT PART)
            page.addStyleTag(new Page.AddStyleTagOptions()
                    .setContent("""
                        @page {
                            size: A4;
                            margin: 0;
                        }
                        html, body {
                            margin: 0;
                            padding: 0;
                            width: 100%;
                            height: 100%;
                            background: white;
                        }
                        body {
                            box-sizing: border-box;
                        }
                    """));

            // Generate PDF (FULL PAGE, NO BORDER)
            page.pdf(new Page.PdfOptions()
                    .setPath(Paths.get(pdfFilePath))
                    .setFormat("A4")
                    .setPrintBackground(true)
                    .setPreferCSSPageSize(true)
                    .setScale(1)
                    .setMargin(new Margin()
                            .setTop("0")
                            .setRight("0")
                            .setBottom("0")
                            .setLeft("0"))
            );

            browser.close();

            System.out.println("✅ Full-page PDF generated successfully: " + pdfFilePath);
        }
    }
}
