package com.example.springbootcharts.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import com.example.springbootcharts.dto.geoLocation;
import com.example.springbootcharts.dto.loginhour;
import com.example.springbootcharts.model.RegisterRecord;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Repository
public class AnalyticsDAO {

    @Autowired
    private MongoTemplate template;
    
    public List<RegisterRecord> getYearlyRegistrationRecord(int year) {
        LocalDate startDate = LocalDate.of(year, 1, 1);
        LocalDate endDate = LocalDate.of(year + 1, 1, 1).minusDays(1);
        Date startDateTime = Date.from(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date endDateTime = Date.from(endDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Criteria criteria = Criteria.where("registration_date").gte(startDateTime).lt(endDateTime);
        Query query = new Query(criteria);
        return template.find(query, RegisterRecord.class);

    }

    public List<loginhour> getDayWiseRecord(Date date) {
        LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Date startDate = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date endDate = Date.from(localDate.atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant());

    Aggregation aggregation = Aggregation.newAggregation(
        Aggregation.match(Criteria.where("login_date").gte(startDate).lte(endDate)),
        Aggregation.project().andExpression("hour('$login_date')").as("hourOfDay"), 
        Aggregation.group("hourOfDay").count().as("count"),
        Aggregation.project().and("_id").as("hour").and("count").as("count")
    );


        AggregationResults<loginhour> result = template.aggregate(aggregation, "login_record", loginhour.class);
        List<loginhour> mappedResults = result.getMappedResults();
        return mappedResults;
    }

    public List<geoLocation> getGeoLocations() {
        Aggregation aggregation = Aggregation.newAggregation(
            Aggregation.group("lat", "lon", "city")
                    .count().as("count"),
            Aggregation.project("count")
                    .andExclude("_id")
                    .and("lat").as("lat")
                    .and("lon").as("lon")
                    .and("city").as("name")
        );

        AggregationResults<geoLocation> results = template.aggregate(aggregation, "registration_record", geoLocation.class);
        return results.getMappedResults();

    }
}
