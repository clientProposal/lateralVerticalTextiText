package com.demo;


import com.itextpdf.kernel.pdf.PdfDocument;  
import com.itextpdf.kernel.pdf.PdfWriter;  
import com.itextpdf.kernel.geom.PageSize;  
import com.itextpdf.layout.Document;  
import com.itextpdf.layout.element.Paragraph;  
import com.itextpdf.layout.properties.TextAlignment;  
import com.itextpdf.layout.properties.VerticalAlignment;  
  
import java.io.FileNotFoundException;  
import java.io.IOException;
  
public class App {  
    public static void main(String[] args) throws FileNotFoundException, IOException {  
        String dest = "./vertical-paragraphs.pdf";  
          
        try (Document document = new Document(new PdfDocument(new PdfWriter(dest)), PageSize.A4)) {  
            String text = "Párrafo vertical en el lateral de la página";  
              
            float pageWidth = PageSize.A4.getWidth();  
            float pageHeight = PageSize.A4.getHeight();  
            float margin = 50;  

            // Izquierdo
              
            document.showTextAligned(  
                text,  
                margin,                           // x 
                pageHeight / 2,                   // y 
                TextAlignment.LEFT,  
                VerticalAlignment.MIDDLE,  
                (float) -Math.PI / 2              // -90 grados
            );  
              
            // Derecho
            document.showTextAligned(  
                text,  
                pageWidth - margin,               // x  
                pageHeight / 2,                   // y
                TextAlignment.RIGHT,  
                VerticalAlignment.MIDDLE,  
                (float) Math.PI / 2               // 90 grados
            );  
        }  
    }  
}