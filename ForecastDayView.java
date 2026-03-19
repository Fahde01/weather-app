package model;

public class ForecastDayView {
    private final String dayLabel;
    private final WeatherSnapshot daySnapshot;
    private final WeatherSnapshot nightSnapshot;

    public ForecastDayView(String dayLabel, WeatherSnapshot daySnapshot, WeatherSnapshot nightSnapshot) {
        this.dayLabel = dayLabel;
        this.daySnapshot = daySnapshot;
        this.nightSnapshot = nightSnapshot;
    }

    public String getDayLabel() { return dayLabel; }
    public WeatherSnapshot getDaySnapshot() { return daySnapshot; }
    public WeatherSnapshot getNightSnapshot() { return nightSnapshot; }
}
