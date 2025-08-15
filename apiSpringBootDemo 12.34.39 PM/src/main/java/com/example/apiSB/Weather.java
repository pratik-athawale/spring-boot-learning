package com.example.apiSB;

@SuppressWarnings("unused")
public class Weather {

    private CurrentWeather current_weather;
    private Double elevation;
    private Double generationtime_ms;
    private Double latitude;
    private Double longitude;
    private String timezone;
    private String timezone_abbreviation;
    private Long utc_offset_seconds;

    public CurrentWeather getCurrent_weather() {
        return current_weather;
    }

    public void setCurrent_weather(CurrentWeather current_weather) {
        this.current_weather = current_weather;
    }

    public Double getElevation() {
        return elevation;
    }

    public void setElevation(Double elevation) {
        this.elevation = elevation;
    }

    public Double getGenerationtime_ms() {
        return generationtime_ms;
    }

    public void setGenerationtime_ms(Double generationtime_ms) {
        this.generationtime_ms = generationtime_ms;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getTimezone_abbreviation() {
        return timezone_abbreviation;
    }

    public void setTimezone_abbreviation(String timezone_abbreviation) {
        this.timezone_abbreviation = timezone_abbreviation;
    }

    public Long getUtc_offset_seconds() {
        return utc_offset_seconds;
    }

    public void setUtc_offset_seconds(Long utc_offset_seconds) {
        this.utc_offset_seconds = utc_offset_seconds;
    }

//    @Override
//    public String toString() {
//        return "Weather{" +
//                "current_weather=" + current_weather +
//                ", elevation=" + elevation +
//                ", generationtime_ms=" + generationtime_ms +
//                ", latitude=" + latitude +
//                ", longitude=" + longitude +
//                ", timezone='" + timezone + '\'' +
//                ", timezone_abbreviation='" + timezone_abbreviation + '\'' +
//                ", utc_offset_seconds=" + utc_offset_seconds +
//                '}';
//    }

}

