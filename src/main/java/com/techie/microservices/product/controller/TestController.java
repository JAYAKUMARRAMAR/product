package com.techie.microservices.product.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping
    public String HelloWorld()
    {
        return "hello world from jvl code!!!";
    }

    @PostMapping
    public List<String> listOfName()
    {
        List<String> names = new ArrayList<>();
        names.add("Jaya");
        names.add("kumar");
        names.add("prakash");
        names.add("packi");
        return names;
    }
}
