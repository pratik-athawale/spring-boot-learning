package com.example.apiSB;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

@Controller
public class WeatherController {

    @GetMapping("/weather")
    public String getWeather(Model model) {
        String apiUrl = "https://api.open-meteo.com/v1/forecast?latitude=52.52&longitude=13.41&current_weather=true";

        RestTemplate restTemplate = new RestTemplate();
        Weather wObj = restTemplate.getForObject(apiUrl, Weather.class);
        System.out.println("printing wObj : " + wObj);

        model.addAttribute("wObj", wObj);

        return "weather";
    }

    @GetMapping("/temo")
    public String getTemo(Model model) {
        model.addAttribute("name", "Pratik");
        return "temo";
    }
}

