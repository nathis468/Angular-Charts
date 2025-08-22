package com.example.springbootcharts.model;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "registration_record")
public class RegisterRecord {
    @Id
    private String _id;
    private String name;
    private String email;
    @Field("registration_date")
    private Date registrationDate;
    private String city;
    private Double lat;
    private Double lon;
}
