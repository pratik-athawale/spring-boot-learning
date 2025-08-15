package com.example.springBootDemo3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MyController {

    @RequestMapping("greet")
//    @ResponseBody
    public String greet(){
        System.out.println("reached here");
//        return "hello world";
        return "greeting.html";
    }

    @GetMapping("/greeting")
    public String greeting(@RequestParam(name="name1", required=true, defaultValue="World") String name, Model model) {
        model.addAttribute("name", name);
        return "greeting";
    }
}
