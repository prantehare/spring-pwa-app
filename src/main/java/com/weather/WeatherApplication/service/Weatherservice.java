package com.weather.WeatherApplication.service;

import com.weather.WeatherApplication.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class Weatherservice {

    @Value("${weather.api.key}")
    private String apikey;

    @Value("${weather.api.url}")
    private String apiurl;

    @Value("${weather.api.forecast.url}")
    private String apiForecateurl;

  private   RestTemplate template = new RestTemplate();


  public Weatherresponse getdata(String city){
        String url = apiurl+"?key="+apikey+"&q="+city;
       Root response=  template.getForObject(url,Root.class);

        Weatherresponse weatherresponse = new Weatherresponse();
        String c = response.getLocation().getName();
        String region = response.getLocation().getRegion();
        String country = response.getLocation().getCountry();
        String condition = response.getCurrent().getCondition().getText();
        Double temp = response.getCurrent().getTemp_c();
        weatherresponse.setCity(c);
        weatherresponse.setCondition(condition);
        weatherresponse.setCountry(country);
        weatherresponse.setRegion(region);
        weatherresponse.setTemperature(temp);

       return weatherresponse;
    }

    public WeatherForeCast getForecast(String city, int days){


        Weatherresponse  weather =   getdata(city);
        WeatherForeCast forCast = new WeatherForeCast();
          forCast.setWeatherresponse(weather);

          List<DayTemp> dayTemps = new ArrayList<>();

        String url = apiForecateurl+"?key="+apikey+"&q="+city+"&days="+days;
        Root response=  template.getForObject(url,Root.class);
        Forecast forecast = response.getForecast();
        ArrayList<Forecastday> forecastday = forecast.getForecastday();
        for (Forecastday day:forecastday){
                DayTemp d= new DayTemp();
                d.setDate(day.getDate());
                d.setMinTemp(day.getDay().mintemp_c);
            d.setAvgTemp(day.getDay().avgtemp_c);
            d.setMaxTemp(day.getDay().maxtemp_c);
            dayTemps.add(d);
        }
        forCast.setDayTemp(dayTemps);
        return forCast;
//

    }

}
