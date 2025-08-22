package com.example.springbootcharts.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.springbootcharts.model.RegisterRecord;

@Repository
public interface RegisterRecordRepository extends MongoRepository<RegisterRecord, String>{
    
}
