package com.personal.converterfromxmltocsv.boot;

import com.personal.converterfromxmltocsv.service.RadarConverterService;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ConverterFromXmlToCsvApplication {

    public static void main(String[] args) {
        String input = "content.xml";
        String output = "radars.csv";

        RadarConverterService service = new RadarConverterService();
        service.convert(input, output);
    }
}