package tech.seungwon.topdf;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/pdf")
class GeneratePdf {
    private final String SUBFIX = ".pdf";
    private final String PAPER_FORMAT = "A4";
    private final String DIRECTORY = "pdfs";

    @PostMapping
    String executeWith(@RequestBody final Url url) {
        try (final Playwright playwright = Playwright.create()) {
            final Browser browser = playwright.chromium().launch();
            final Page page = browser.newPage();
            page.navigate(url.url());

            final Path tempDir = Files.createTempDirectory(DIRECTORY);
            final String filename = UUID.randomUUID() + SUBFIX;
            final Path pdfPath = Paths.get(tempDir.toString(), filename);

            page.pdf(new Page.PdfOptions().setPath(pdfPath).setFormat(PAPER_FORMAT));

            return pdfPath.toString();
        } catch (final IOException e) {
            throw new RuntimeException("Failed to create temp directory for PDF", e);
        } catch (final Exception e) {
            throw new RuntimeException("Failed to generate PDF from URL: " + url, e);
        }
    }
}
