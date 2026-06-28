package util;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.graphics.image.*;

import java.awt.image.BufferedImage;
import java.io.IOException;

public class PdfImageCompressor {

    public void compressImages(PDDocument document) throws IOException {
        for (PDPage page : document.getPages()) {
            for (COSName name : page.getResources().getXObjectNames()) {
                if (page.getResources().isImageXObject(name)) {

                    PDImageXObject image =
                        (PDImageXObject) page.getResources().getXObject(name);

                    BufferedImage buffered = image.getImage();

                    // Recria com compressão JPEG (perde qualidade)
                    PDImageXObject compressed =
                        JPEGFactory.createFromImage(document, buffered, 0.5f);

                    page.getResources().put(name, compressed);
                }
            }
        }
    }
}