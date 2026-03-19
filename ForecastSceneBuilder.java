package scene;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import model.ForecastDayView;
import model.WeatherSnapshot;

import java.util.List;

public class ForecastSceneBuilder extends WeatherSceneTemplate {
    private final List<ForecastDayView> forecastDays;
    private final WeatherSnapshot themeSnapshot;
    private final Runnable onBack;

    public ForecastSceneBuilder(List<ForecastDayView> forecastDays, WeatherSnapshot themeSnapshot, Runnable onBack) {
        this.forecastDays = forecastDays;
        this.themeSnapshot = themeSnapshot;
        this.onBack = onBack;
    }

    @Override
    protected Node createNavigationNode() {
        Button backButton = new Button("← Back");
        styleSecondaryButton(backButton);
        backButton.setOnAction(event -> onBack.run());
        return backButton;
    }

    @Override
    protected Node buildBody() {
        VBox box = new VBox(18);
        box.setAlignment(Pos.TOP_CENTER);

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(16));
        grid.setAlignment(Pos.CENTER);

        String[] headers = {"Day", "Day Temp", "Night Temp", "Wind Speed", "Wind Direction", "Precip."};
        for (int col = 0; col < headers.length; col++) {
            grid.add(createTableCell(headers[col], true), col, 0);
        }

        int row = 1;
        for (ForecastDayView day : forecastDays) {
            grid.add(createTableCell(day.getDayLabel(), false), 0, row);
            grid.add(createTableCell(formatTemperature(day.getDaySnapshot()), false), 1, row);
            grid.add(createTableCell(formatTemperature(day.getNightSnapshot()), false), 2, row);
            grid.add(createTableCell(day.getDaySnapshot().getWindSpeed() + " / " + day.getNightSnapshot().getWindSpeed(), false), 3, row);
            grid.add(createTableCell(day.getDaySnapshot().getWindDirection() + " / " + day.getNightSnapshot().getWindDirection(), false), 4, row);
            grid.add(createTableCell(day.getDaySnapshot().getPrecipitationText() + " / " + day.getNightSnapshot().getPrecipitationText(), false), 5, row);
            row++;
        }

        Label footer = new Label("Includes day and night temperatures, wind speed, wind direction, and precipitation probability.");
        footer.setFont(Font.font("Arial", 13));

        box.getChildren().addAll(grid, footer);
        return box;
    }

    private String formatTemperature(WeatherSnapshot snapshot) {
        return snapshot.getTemperature() + "°" + snapshot.getTemperatureUnit();
    }

    @Override
    protected String getSceneTitle() {
        return "3-Day Forecast";
    }

    @Override
    protected String getSceneSubtitle() {
        return "Day and night outlook for Chicago";
    }

    @Override
    protected WeatherSnapshot getThemeSnapshot() {
        return themeSnapshot;
    }

    @Override
    protected double getSceneWidth() {
        return 980;
    }

    @Override
    protected double getSceneHeight() {
        return 620;
    }
}
