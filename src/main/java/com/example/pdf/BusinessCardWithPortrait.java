package com.example.pdf;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class BusinessCardWithPortrait {

    private static final float CARD_WIDTH = 241f;
    private static final float CARD_HEIGHT = 156f;

    public static void main(String[] args) throws IOException {

        //File imageFile = new File("portrait.jpg");
        InputStream stream = Thread.currentThread().getContextClassLoader().getResourceAsStream("portrait.jpg");
        ByteArrayInputStream bais = new ByteArrayInputStream(stream.readAllBytes());
        byte[] b = bais.readAllBytes();

        try (PDDocument document = new PDDocument()) {

            PDPage page = new PDPage(new PDRectangle(CARD_WIDTH, CARD_HEIGHT));
            document.addPage(page);

            //PDImageXObject portrait = PDImageXObject.createFromFileByContent(imageFile, document);
            PDImageXObject portrait = PDImageXObject.createFromByteArray(document, b, "portrait.jpg");

            try (PDPageContentStream cs = new PDPageContentStream(document, page)) {

                float margin = 10f;
                float imageWidth = 80f;
                float imageHeight = CARD_HEIGHT - 2 * margin;

                cs.drawImage(portrait, margin, margin, imageWidth, imageHeight);

                float textX = margin + imageWidth + 12f;
                float textY = CARD_HEIGHT - 30f;

                cs.beginText();
                cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
                cs.newLineAtOffset(textX, textY);
                cs.showText("Alex Johnson");
                cs.endText();

                cs.beginText();
                cs.setFont(PDType1Font.HELVETICA, 9);
                cs.newLineAtOffset(textX, textY - 16);
                cs.showText("Senior Software Engineer");
                cs.endText();

                cs.beginText();
                cs.setFont(PDType1Font.HELVETICA, 8);
                cs.newLineAtOffset(textX, textY - 32);
                cs.showText("alex.johnson@example.com");
                cs.endText();

                cs.beginText();
                cs.setFont(PDType1Font.HELVETICA, 8);
                cs.newLineAtOffset(textX, textY - 44);
                cs.showText("+1 555 123 4567");
                cs.endText();

                cs.beginText();
                cs.setFont(PDType1Font.HELVETICA, 8);
                cs.newLineAtOffset(textX, textY - 56);
                cs.showText("www.example.com");
                cs.endText();
            }

            document.save("business-card.pdf");
        }
    }
}
