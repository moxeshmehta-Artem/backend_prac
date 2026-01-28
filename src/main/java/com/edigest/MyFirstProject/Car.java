package com.edigest.MyFirstProject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Car {
    @Autowired
    private Dog dog;

    @GetMapping("/car/drive")
    public String ok()
    {
        return dog.fun();
    }
}
