package com.example.springboottestingdemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HomeServiceTest {

    private static final String first_name = "Pratik";
    private static final String last_name = "Athawale";

    private static final String testPrefix = "Mr.";
    private HomeService homeService;

    @Test
    void testHomeService() {
        homeService = new HomeService(testPrefix);
        String msg = homeService.prefix(first_name, last_name);
        assertEquals(testPrefix+" "+first_name+" "+last_name, msg, "test case failed");
    }
}
