package com.example.springbootapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class MyController {

    @Autowired
    AlienRepo repo;



    //----------------- using to string
//    @RequestMapping("/aliens")
//    @ResponseBody
//    public String aliens()
//    {
//        return repo.findAll().toString();
//    }
//
//    @RequestMapping("/alien/{aid}")
//    @ResponseBody
//    public String aliens(@PathVariable("aid") int id)
//    {
//        return repo.findById(id).toString();
//    }

    //--------------------- using in JSON format ------------

    @RequestMapping("/alien")
    @ResponseBody
    public List<Alien> aliens()
    {
        return repo.findAll();
    }

    @RequestMapping("/alien/{aid}")
    @ResponseBody
    public Optional<Alien> aliens(@PathVariable("aid") int id)
    {
        return repo.findById(id);
    }

    @PostMapping("/alien")
    @ResponseBody
    public Alien addAlien1(@RequestBody Alien alien)
    {
        repo.save(alien);
        return alien;
    }

    @DeleteMapping("/alien/{aid}")
    @ResponseBody
    public Alien deleteAlien(@PathVariable int aid)
    {
        Alien a = repo.findById(aid).orElse(new Alien());;
        repo.delete(a);

        return a;
    }

    @PutMapping("/alien")
    @ResponseBody
    public Alien updateAlien1(@RequestBody Alien alien)
    {
        repo.save(alien);
        return alien;
    }
    //--------------------
}
