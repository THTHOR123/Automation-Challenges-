package DataDriven;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

public class WriteDataToPdf {

	public static void main(String[] args) {
		
		try (PDDocument document = new PDDocument()) {

            // Create a blank page
            PDPage page = new PDPage();
            document.addPage(page);

            // Write text to the page
            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
            	PDType1Font font = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
                contentStream.beginText();
                contentStream.setFont(font, 14);
                contentStream.newLineAtOffset(100, 700); // X=100, Y=700
                contentStream.showText("Hello, this is written into PDF using PDFBox 3.x!");
                contentStream.endText();
            }

            // Save PDF to file
            document.save("written.pdf");
            System.out.println("PDF created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
	}
}
