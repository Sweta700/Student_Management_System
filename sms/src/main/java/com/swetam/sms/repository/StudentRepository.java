package com.swetam.sms.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.swetam.sms.entity.Students;

public interface StudentRepository extends MongoRepository<Students, String> {

}
