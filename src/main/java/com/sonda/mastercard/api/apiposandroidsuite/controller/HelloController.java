/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sonda.mastercard.api.apiposandroidsuite.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author jorge.cisneros
 */
@RestController
@RequestMapping("/")
public class HelloController {
    
    @Value("${message}")
    private String message;
    
    @DateTimeFormat(pattern = "yyyy/MM/dd HH:mm:ss")
    private LocalDateTime eventTimeDate;
    DateTimeFormatter dateTimeFormatter =  DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public String hello() {
        eventTimeDate = LocalDateTime.now();
        return String.format("\"Hola Mundo, mi ENV es [%s]!\" %s", message, dateTimeFormatter.format(eventTimeDate));
    }
    @GetMapping("/hello")
    public String sendGreetings() {
        return hello();
    }
    
}
