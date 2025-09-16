package com.ticketbooking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController
{
    @GetMapping("/first")
    public String sayFirst()
    {
        System.out.println("hello ticket system is running! fine/");
        return "api is called second time";
    }

}
