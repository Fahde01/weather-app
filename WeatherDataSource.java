package adapter;

import model.ForecastDayView;
import model.WeatherSnapshot;

import java.util.List;

public interface WeatherDataSource {
    WeatherSnapshot getCurrentWeather();
    List<ForecastDayView> getThreeDayForecast();
    void refresh();
    boolean hasData();
}
