package model;

public class WeatherSnapshot {
    private final String displayName;
    private final boolean daytime;
    private final int temperature;
    private final String temperatureUnit;
    private final String shortForecast;
    private final String detailedForecast;
    private final String windSpeed;
    private final String windDirection;
    private final String precipitationText;

    public WeatherSnapshot(String displayName, boolean daytime, int temperature, String temperatureUnit,
                           String shortForecast, String detailedForecast, String windSpeed,
                           String windDirection, String precipitationText) {
        this.displayName = displayName;
        this.daytime = daytime;
        this.temperature = temperature;
        this.temperatureUnit = temperatureUnit;
        this.shortForecast = shortForecast;
        this.detailedForecast = detailedForecast;
        this.windSpeed = windSpeed;
        this.windDirection = windDirection;
        this.precipitationText = precipitationText;
    }

    public String getDisplayName() { return displayName; }
    public boolean isDaytime() { return daytime; }
    public int getTemperature() { return temperature; }
    public String getTemperatureUnit() { return temperatureUnit; }
    public String getShortForecast() { return shortForecast; }
    public String getDetailedForecast() { return detailedForecast; }
    public String getWindSpeed() { return windSpeed; }
    public String getWindDirection() { return windDirection; }
    public String getPrecipitationText() { return precipitationText; }
}
