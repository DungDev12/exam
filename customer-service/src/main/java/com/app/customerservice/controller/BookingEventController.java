package com.app.customerservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers/book")
public class BookingEventController {

    @GetMapping
    public String helloBookingEventController(){
        return "hello booking event controller";
    }
}
