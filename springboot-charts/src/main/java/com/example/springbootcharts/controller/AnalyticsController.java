package com.example.springbootcharts.controller;

import java.util.Date;
import java.time.Month;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootcharts.dto.geoRecord;
import com.example.springbootcharts.dto.loginhour;
import com.example.springbootcharts.model.RegisterRecord;
import com.example.springbootcharts.model.loginreport;
import com.example.springbootcharts.model.registerreport;
import com.example.springbootcharts.service.AnalyticsService;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/analytics")
@CrossOrigin()
public class AnalyticsController {
    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/yearlyregisterrecord")
    public ResponseEntity<List<loginreport>> getYearlyRegisterRecordRecordController(@RequestParam("selectedYear") int year) {
        return new ResponseEntity<>(analyticsService.getRegisterYearlyRecord(year),HttpStatus.OK);
    }

    @GetMapping("/registerrecord")
    public ResponseEntity<List<registerreport>> getRegisterRecordController() {
        return new ResponseEntity<>(analyticsService.getRegisterdLocationCount(),HttpStatus.OK);
    }  

    @GetMapping("/daywiserecord")
    public ResponseEntity<List<loginhour>> getDayWiseRecordController(@RequestParam  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date date) {
        return new ResponseEntity<>(analyticsService.getDayWiseRecord(date),HttpStatus.OK);
    }  

    @GetMapping("/georecord")
    public ResponseEntity<List<geoRecord>> getRecordController() {
        return new ResponseEntity<>(analyticsService.getGeoRecordCount(),HttpStatus.OK);
    }  
}   
