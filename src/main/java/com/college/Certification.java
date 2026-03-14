package com.college;

import org.springframework.stereotype.Component;

@Component
public class Certification {
    private int id = 101;
    private String name = "AWS Certified Developer";
    private String dateOfCompletion = "2024-03-15";

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name + ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}
