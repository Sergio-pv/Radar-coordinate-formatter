package com.personal.converterfromxmltocsv.repository;

import com.personal.converterfromxmltocsv.model.Coordinate;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class RadarXmlRepository {

    private static final Logger LOGGER = Logger.getLogger(RadarXmlRepository.class.getName());

    public List<Coordinate> loadCoordinates(String xmlFileName) {
        List<Coordinate> list = new ArrayList<>();
        try {
            InputStream inputStream;
            if (xmlFileName.startsWith("http://") || xmlFileName.startsWith("https://")) {
                inputStream = new URL(xmlFileName).openStream();
            } else {
                inputStream = new FileInputStream(xmlFileName);
            }

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(inputStream);

            NodeList latitudes = doc.getElementsByTagName("_0:latitude");
            NodeList longitudes = doc.getElementsByTagName("_0:longitude");
            int count = Math.min(latitudes.getLength(), longitudes.getLength());

            for (int i = 0; i < count; i++) {
                double lat = Double.parseDouble(latitudes.item(i).getTextContent().trim());
                double lon = Double.parseDouble(longitudes.item(i).getTextContent().trim());
                list.add(new Coordinate(lat, lon));
            }

        } catch (Exception e) {
            LOGGER.severe("Error reading XML: " + e.getMessage());
        }
        return list;
    }
}
