package com.personal.converterfromxmltocsv;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

@SpringBootApplication
public class ConverterFromXmlToCsvApplication {

    public static void main(String[] args) {
        try {
            File inputFile = new File("content.xml");
            if (!inputFile.exists()) {
                System.err.println("❌ No se encuentra el content.xml en la misma carpeta.");
                return;
            }

            // Leer el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(inputFile);

            NodeList latitudes = doc.getElementsByTagName("_0:latitude");
            NodeList longitudes = doc.getElementsByTagName("_0:longitude");

            int count = Math.min(latitudes.getLength(), longitudes.getLength());

            File csvFile = new File("radars.csv");
            try (PrintWriter writer = new PrintWriter(new FileWriter(csvFile))) {
                for (int i = 0; i < count; i++) {
                    String lat = latitudes.item(i).getTextContent().trim();
                    String lon = longitudes.item(i).getTextContent().trim();
                    writer.printf("%s,%s%n", lat, lon);
                }
            }

            System.out.printf("✅ Conversión completada: %d coordenadas guardadas en radars.csv%n", count);

        } catch (Exception e) {
            System.err.println("❌ Error procesando el archivo: " + e.getMessage());
        }
    }
}