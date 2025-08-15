package com.example.springbootform;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class GreetingController {

    @GetMapping("/form")
    public String greetingForm(Model model) {
        model.addAttribute("formData", new FormData());
        return "form";
    }

    @PostMapping("/form")
    public String greetingSubmit(@ModelAttribute FormData formData, Model model) {
        model.addAttribute("formData", formData);
        return "result";
    }

}
