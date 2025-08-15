package com.example.springboottestingdemo;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {
    @Resource
    private HomeService homeService;


//    hit localhost://8080/Pratik?last_name=Athawale
    @GetMapping("/{first_name}")
    public Map<String, String> greeting(@PathVariable("first_name") String first_name, @RequestParam("last_name") String last_name) {
//        System.out.println("greeting executed");
        String prefixedMessage = homeService.prefix(first_name, last_name);
        return Collections.singletonMap("name", prefixedMessage);
    }

    public void setHomeService(HomeService homeService) {
        this.homeService = homeService;
    }
}
