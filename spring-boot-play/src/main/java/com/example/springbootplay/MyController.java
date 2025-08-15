package com.example.springbootplay;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

//add all url related things here

@Controller
public class MyController {

    //  hit http://localhost:8080/greeting?name=Pratik
    @RequestMapping("/greeting")
    public String greeting(String name, Model model)
    {
        model.addAttribute("uname", name);
        return "greeting";
    }

    //  hit http://localhost:8080/welcome?name=Pratik
    @RequestMapping("/welcome")
    public String welcome(@RequestParam("name") String user_name, Model model)
    {
        model.addAttribute("uname", user_name);
        return "greeting";
    }

    //  hit http://localhost:8080/greetAlien?aid=1&aname=jadoo&tech=superoptic
    @RequestMapping("/greetAlien")
    public String greetAlien(Alien alien, Model model)
    {
        model.addAttribute("obj", alien);
        return "greetAlien";
    }
}
