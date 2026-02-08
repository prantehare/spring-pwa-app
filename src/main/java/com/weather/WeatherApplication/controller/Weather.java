package com.weather.WeatherApplication.controller;

import com.weather.WeatherApplication.dto.WeatherForeCast;
import com.weather.WeatherApplication.dto.Weatherresponse;
import com.weather.WeatherApplication.service.Weatherservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Weather")
@CrossOrigin
public class Weather {


    @Autowired
    public Weatherservice service;


    @GetMapping("/my/{city}")
    public Weatherresponse getmessage(@PathVariable String city){
       return service.getdata(city);

    }

    @GetMapping("/forecast")
    public WeatherForeCast getForecast(@RequestParam String city , @RequestParam int days){
        return service.getForecast(city,days);

    }


}
