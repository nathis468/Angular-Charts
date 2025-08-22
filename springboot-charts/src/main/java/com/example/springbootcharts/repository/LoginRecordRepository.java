package com.example.springbootcharts.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.springbootcharts.model.LoginRecord;

@Repository
public interface LoginRecordRepository extends MongoRepository<LoginRecord, String>{
    
}
