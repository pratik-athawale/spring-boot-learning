package com.example.apiSB;

public class CurrentWeather {

    private Long is_day;
    private Double temperature;
    private String time;
    private Long weathercode;
    private Long winddirection;
    private Double windspeed;

    public Long getIs_day() {
        return is_day;
    }

    public void setIs_day(Long is_day) {
        this.is_day = is_day;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Long getWeathercode() {
        return weathercode;
    }

    public void setWeathercode(Long weathercode) {
        this.weathercode = weathercode;
    }

    public Long getWinddirection() {
        return winddirection;
    }

    public void setWinddirection(Long winddirection) {
        this.winddirection = winddirection;
    }

    public Double getWindspeed() {
        return windspeed;
    }

    public void setWindspeed(Double windspeed) {
        this.windspeed = windspeed;
    }

//    @Override
//    public String toString() {
//        return "CurrentWeather{" +
//                "is_day=" + is_day +
//                ", temperature=" + temperature +
//                ", time='" + time + '\'' +
//                ", weathercode=" + weathercode +
//                ", winddirection=" + winddirection +
//                ", windspeed=" + windspeed +
//                '}';
//    }
}
