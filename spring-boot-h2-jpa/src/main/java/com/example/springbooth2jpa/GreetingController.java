package com.example.springbooth2jpa;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class GreetingController {

    @Autowired
    UsersRepo repo;

    @GetMapping("/form")
    public String greetingForm(Model model) {
        model.addAttribute("user", new User());
        // form will this object only to store the input data and send as a post response
        return "form";
    }

    @PostMapping("/form")
    // also works if not include @ModelAttribute
    public String greetingSubmit(@ModelAttribute User user, Model model) {
        repo.save(user);
        System.out.println(user);
        // model.addAttribute("user", user);    // this seems unnecessary
        return "result";
    }

    @RequestMapping("/getUser")
    public String getUser(@RequestParam int uid, Model model) {
        User user = repo.findById(uid).orElse(new User());
        System.out.println(user);
        model.addAttribute("user", user);    // this seems unnecessary
        return "result";
    }

}

