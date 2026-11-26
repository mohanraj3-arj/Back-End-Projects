package com.example.inventory_service.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping("/api/testing")
public class testing {

    
    
    @GetMapping("/check")
    public int testing(){
        return 20 + 30;
    }

}
