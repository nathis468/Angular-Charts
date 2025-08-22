package com.example.springbootcharts.service;

import java.time.LocalDate;
import java.time.Month;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.aggregation.DateOperators.Hour;
import org.springframework.stereotype.Service;

import com.example.springbootcharts.dao.AnalyticsDAO;
import com.example.springbootcharts.dto.geoRecord;
import com.example.springbootcharts.dto.loginhour;
import com.example.springbootcharts.model.LoginRecord;
import com.example.springbootcharts.model.RegisterRecord;
import com.example.springbootcharts.model.loginreport;
import com.example.springbootcharts.model.registerreport;
import com.example.springbootcharts.repository.LoginRecordRepository;
import com.example.springbootcharts.repository.RegisterRecordRepository;


@Service
public class AnalyticsService {
    @Autowired
    private LoginRecordRepository loginRecordRepo;

    @Autowired
    private RegisterRecordRepository registerRecordRepo;

    @Autowired
    private AnalyticsDAO analyticsDAO;

    public List<loginreport> getRegisterYearlyRecord(int year) {
        List<RegisterRecord> list1 = analyticsDAO.getYearlyRegistrationRecord(year);

        TreeMap<Month, Integer> monthDetails = new TreeMap<>();

        for (RegisterRecord registerRecord : list1) {
            LocalDate date = registerRecord.getRegistrationDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            if(monthDetails.containsKey(date.getMonth()) == true){
                monthDetails.put(date.getMonth(),monthDetails.get(date.getMonth())+1);
            }
            else{
                monthDetails.put(date.getMonth(),1);
            }
        }

        for (Month month : Month.values()) {
            monthDetails.putIfAbsent(month, 0);
        }

        List<loginreport> logindata = new ArrayList<>();
        for (Map.Entry<Month, Integer> entry : monthDetails.entrySet()) {
            loginreport monthlyIncome = new loginreport(entry.getKey().toString(), entry.getValue());
            logindata.add(monthlyIncome);
        }

        return logindata;

    }

    public List<loginreport> getLoginRecord(){
        
        List<LoginRecord> list1 = loginRecordRepo.findAll();

        TreeMap<Month, Integer> monthDetails = new TreeMap<>();

        for (LoginRecord loginRecord : list1) {
            LocalDate date = loginRecord.getLoginDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            if(monthDetails.containsKey(date.getMonth()) == true){
                monthDetails.put(date.getMonth(),monthDetails.get(date.getMonth())+1);
            }
            else{
                monthDetails.put(date.getMonth(),1);
            }
        }

        for (Month month : Month.values()) {
            monthDetails.putIfAbsent(month, 0);
        }

        List<loginreport> logindata = new ArrayList<>();
        for (Map.Entry<Month, Integer> entry : monthDetails.entrySet()) {
            loginreport monthlyIncome = new loginreport(entry.getKey().toString(), entry.getValue());
            logindata.add(monthlyIncome);
        }

        return logindata;
    }

    public List<registerreport> getRegisterdLocationCount() {
        List<RegisterRecord> getAllRecord = registerRecordRepo.findAll();

        HashMap<String, Integer> mapCount = new HashMap<>();

        for(RegisterRecord record: getAllRecord){
            if(mapCount.containsKey(record.getCity()) == true){
                mapCount.put(record.getCity(),mapCount.get(record.getCity())+1);
            }
            else{
                mapCount.put(record.getCity(),1);
            }
        }

        List<registerreport> result = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : mapCount.entrySet()) {
            registerreport registercount = new registerreport(entry.getKey(), entry.getValue());
            result.add(registercount);
        }    

        List<registerreport> result2 = result.subList(0, Math.min(result.size(), 50));;

        return result2;
    }

    public List<geoRecord> getGeoRecordCount() {
        List<RegisterRecord> result = registerRecordRepo.findAll();

        List<geoRecord> result2 = new ArrayList<>();

        int limit = Math.min(result.size(), 1000);
        for (int i = 0; i < limit; i++) {
            RegisterRecord registerRecord = result.get(i);
            geoRecord geoRecord = new geoRecord();
            geoRecord.setCity(registerRecord.getCity());
            geoRecord.setLat(registerRecord.getLat());
            geoRecord.setLon(registerRecord.getLon());
    
            result2.add(geoRecord);
        }
    
        return result2;
    }

    public List<loginhour> getDayWiseRecord(Date date) {
        List<loginhour> result1 = analyticsDAO.getDayWiseRecord(date);

        HashMap<Integer, Integer> hm = new HashMap<>();
        for (loginhour loginhour : result1) {
            hm.put(loginhour.getHour(), loginhour.getCount());
        }

        List<loginhour> finalResult = new ArrayList<>();


        for (int hour = 0; hour <= 23; hour++) {
            loginhour record = new loginhour();
            if(hm.containsKey(hour)){
                record.setHour(hour);
                record.setCount(hm.get(hour));
            }
            else{
                record.setHour(hour);
                record.setCount(0);
            }
            finalResult.add(record);
        }
        
        return finalResult;

    }
}
