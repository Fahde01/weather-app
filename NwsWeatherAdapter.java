package adapter;

import model.ForecastDayView;
import model.WeatherSnapshot;
import weather.Period;
import weather.WeatherAPI;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NwsWeatherAdapter implements WeatherDataSource {
    private final String region;
    private final int gridX;
    private final int gridY;
    private List<Period> rawForecast = new ArrayList<>();

    public NwsWeatherAdapter(String region, int gridX, int gridY) {
        this.region = region;
        this.gridX = gridX;
        this.gridY = gridY;
        refresh();
    }

    @Override
    public WeatherSnapshot getCurrentWeather() {
        if (!hasData()) {
            return null;
        }
        return adaptPeriod(rawForecast.get(0), rawForecast.get(0).name);
    }

    @Override
    public List<ForecastDayView> getThreeDayForecast() {
        if (!hasData()) {
            return Collections.emptyList();
        }
        List<ForecastDayView> result = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            int dayIndex = i * 2;
            int nightIndex = dayIndex + 1;
            if (dayIndex >= rawForecast.size()) {
                break;
            }
            WeatherSnapshot day = adaptPeriod(rawForecast.get(dayIndex), rawForecast.get(dayIndex).name);
            WeatherSnapshot night = nightIndex < rawForecast.size()
                    ? adaptPeriod(rawForecast.get(nightIndex), rawForecast.get(nightIndex).name)
                    : new WeatherSnapshot("Night", false, day.getTemperature(), day.getTemperatureUnit(),
                    "Night data unavailable", "Night data unavailable", "N/A", "N/A", "N/A");
            result.add(new ForecastDayView(resolveDayLabel(day.getDisplayName(), i), day, night));
        }
        return result;
    }

    @Override
    public void refresh() {
        List<Period> data = WeatherAPI.getForecast(region, gridX, gridY);
        if (data == null) {
            rawForecast = new ArrayList<>();
        } else {
            rawForecast = data;
        }
    }

    @Override
    public boolean hasData() {
        return rawForecast != null && !rawForecast.isEmpty();
    }

    private WeatherSnapshot adaptPeriod(Period period, String displayName) {
        String precipitation = "N/A";

        precipitation = period.probabilityOfPrecipitation.value + "%";

        return new WeatherSnapshot(
                safe(displayName, "Forecast"),
                period.isDaytime,
                period.temperature,
                safe(period.temperatureUnit, "F"),
                safe(period.shortForecast, "No short forecast available"),
                safe(period.detailedForecast, "No detailed forecast available"),
                safe(period.windSpeed, "N/A"),
                safe(period.windDirection, "N/A"),
                precipitation
        );
    }

    private String resolveDayLabel(String rawName, int offset) {
        if (rawName == null || rawName.isBlank()) {
            return "Day " + (offset + 1);
        }
        if (rawName.toLowerCase().contains("night") && rawForecast.size() > (offset * 2 + 1)) {
            Period period = rawForecast.get(offset * 2 + 1);
            return period.name.replace(" Night", "").replace("Night ", "");
        }
        return rawName.replace(" Night", "");
    }

    private String safe(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }
}
