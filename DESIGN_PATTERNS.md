# Design Patterns Used

## 1. Template Method
The abstract class `scene.WeatherSceneTemplate` defines the fixed algorithm for building every JavaFX scene:

1. create the root pane
2. build and add the header
3. build and add the body
4. build and add the footer
5. apply styling and size

Concrete subclasses customize the steps:
- `scene.TodaySceneBuilder`
- `scene.ForecastSceneBuilder`
- `scene.ErrorSceneBuilder`

This is Template Method because the overall scene-construction workflow is fixed in the base class, while subclasses fill in the variable parts.

## 2. Adapter
The class `adapter.NwsWeatherAdapter` adapts the starter `weather` package to the app's own interface `adapter.WeatherDataSource`.

It converts raw `weather.Period` objects into app-specific model objects:
- `model.WeatherSnapshot`
- `model.ForecastDayView`

This is Adapter because the UI does not consume the starter API directly. Instead, it works through an app-friendly interface that hides the details of the National Weather Service data structures.
