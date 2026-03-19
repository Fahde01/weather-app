import adapter.NwsWeatherAdapter;
import adapter.WeatherDataSource;
import javafx.application.Application;
import javafx.stage.Stage;

import scene.ForecastSceneBuilder;
import scene.TodaySceneBuilder;

public class JavaFX extends Application {
    private static final String REGION = "LOT";
    private static final int GRID_X = 77;
    private static final int GRID_Y = 70;

    private Stage stage;
    private WeatherDataSource dataSource;

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Chicago Weather App");
        this.dataSource = new NwsWeatherAdapter(REGION, GRID_X, GRID_Y);
        showInitialScene();
        this.stage.show();
    }

    private void showInitialScene() {
        showTodayScene();
    }

    private void showTodayScene() {
        TodaySceneBuilder builder = new TodaySceneBuilder(dataSource.getCurrentWeather(), this::showForecastScene);
        stage.setScene(builder.buildScene());
    }

    private void showForecastScene() {
        ForecastSceneBuilder builder = new ForecastSceneBuilder(
                dataSource.getThreeDayForecast(),
                dataSource.getCurrentWeather(),
                this::showTodayScene
        );
        stage.setScene(builder.buildScene());
    }



    public static void main(String[] args) {
        launch(args);
    }
}
