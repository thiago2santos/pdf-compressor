package service;

import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PdfCompressorService {

    public void compress(String inputPath, String outputPath) throws IOException {
        try (PDDocument document = PDDocument.load(new File(inputPath))) {

            // Remove objetos não usados
            document.setAllSecurityToBeRemoved(true);

            // Salva com reorganização
            document.save(outputPath);
        }
    }
}