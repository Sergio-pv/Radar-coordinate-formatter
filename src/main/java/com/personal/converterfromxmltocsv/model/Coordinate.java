package com.personal.converterfromxmltocsv.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Coordinate {
    private final double latitude;
    private final double longitude;
}