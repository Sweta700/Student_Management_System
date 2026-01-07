package com.swetam.sms.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Getter;
import lombok.Setter;

@Document(collection = "students_details")
@Getter
@Setter
public class Students {

    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String email;
}
