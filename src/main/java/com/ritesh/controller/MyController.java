package com.ritesh.controller;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MyController {

    @GetMapping("/sayHello")
    public String sayHello(){
        return "Hello world";
    }
//    public String sayHello(@RequestParam(name = "name", defaultValue = "ritesh")){
//        return "Hello world" + name;
//    }



//    @GetMapping("/sayHello")
//    public String sayHello(@Param())
}
