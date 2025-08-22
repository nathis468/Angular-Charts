package com.example.springbootcharts.dto;

import lombok.Data;

@Data
public class geoLocation {
    private String name;
    private double lat;
    private double lon;
    private int count;
}
