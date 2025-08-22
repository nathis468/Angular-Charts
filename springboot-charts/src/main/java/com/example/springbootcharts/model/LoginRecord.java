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
@Document(collection = "login_record")
public class LoginRecord {
    @Id
    private String _id;

    @Field("email")
    private String email;

    @Field("login_date")
    private Date loginDate;
}
