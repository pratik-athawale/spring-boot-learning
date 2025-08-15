package com.example.springboottestingdemo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class HomeService {
    private final String testPrefix;

    public HomeService(@Value("${prefix.val}") String testPrefix) {
        this.testPrefix = testPrefix;
    }

//    public String prefix(String salute, String name)
    public String prefix(String first_name, String last_name) {
        System.out.println("prefix executed");
        return testPrefix + " " + first_name + " " + last_name;
    }
}
