package com.weather.WeatherApplication.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.List;

@JsonPropertyOrder({ "weatherresponse", "dayTemp" })
public class WeatherForeCast {

    private List<DayTemp> dayTemp;
    private Weatherresponse weatherresponse;



    public Weatherresponse getWeatherresponse() {
        return weatherresponse;
    }

    public void setWeatherresponse(Weatherresponse weatherresponse) {
        this.weatherresponse = weatherresponse;
    }

    public List<DayTemp> getDayTemp() {
        return dayTemp;
    }

    public void setDayTemp(List<DayTemp> dayTemp) {
        this.dayTemp = dayTemp;
    }
}
