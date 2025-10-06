package tech.seungwon.topdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest
public class GeneratePdfTest {

    @Autowired
    private GeneratePdf generatePdf;

    @Test
    void testExecuteWith() {
        // Given
        final String url = "https://seungwon.me";

        // When
        String pdfPathString = null;
        try {
            pdfPathString = generatePdf.executeWith(new Url(url));
            Path pdfPath = Paths.get(pdfPathString);

            // Then
            assertNotNull(pdfPathString);
            assertTrue(Files.exists(pdfPath));
            assertTrue(Files.isRegularFile(pdfPath));
            // Check if file is not empty
            assertTrue(new File(pdfPathString).length() > 0);

        } finally {
            // Clean up the created file
            if (pdfPathString != null) {
                try {
                    Files.deleteIfExists(Paths.get(pdfPathString));
                    // also delete the parent temp directory
                    Files.deleteIfExists(Paths.get(pdfPathString).getParent());
                } catch (Exception e) {
                    // log cleanup error if necessary
                }
            }
        }
    }
}
