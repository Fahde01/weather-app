package scene;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import model.WeatherSnapshot;

public class TodaySceneBuilder extends WeatherSceneTemplate {
    private final WeatherSnapshot snapshot;
    private final Runnable onShowForecast;

    public TodaySceneBuilder(WeatherSnapshot snapshot, Runnable onShowForecast) {
        this.snapshot = snapshot;
        this.onShowForecast = onShowForecast;
    }

    @Override
    protected Node buildBody() {
        VBox content = new VBox(18);
        content.setAlignment(Pos.TOP_CENTER);

        Label sectionLabel = new Label("Today's weather in Chicago");
        sectionLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 18));

        javafx.scene.layout.StackPane graphicCard = createCard();
        graphicCard.setPrefSize(220, 180);
        graphicCard.getChildren().add(createWeatherGraphic(snapshot));

        HBox temperatureBox = new HBox(8);
        temperatureBox.setAlignment(Pos.CENTER);
        Label temperatureLabel = new Label(snapshot.getTemperature() + "°" + snapshot.getTemperatureUnit());
        temperatureLabel.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        Label phaseLabel = new Label(snapshot.isDaytime() ? "Day" : "Night");
        phaseLabel.setFont(Font.font("Arial", 18));
        temperatureBox.getChildren().addAll(temperatureLabel, phaseLabel);

        VBox summaryCard = createInfoCard("Short Description", snapshot.getShortForecast());
        summaryCard.setMaxWidth(480);

        VBox detailCard = createInfoCard("Details",
                "Wind: " + snapshot.getWindSpeed() + " " + snapshot.getWindDirection() + "\n" +
                "Precipitation Chance: " + snapshot.getPrecipitationText() + "\n" +
                snapshot.getDetailedForecast());
        detailCard.setMaxWidth(480);

        Label instructionLabel = new Label("Use the button below to open the 3-day day/night forecast.");
        instructionLabel.setFont(Font.font("Arial", 13));

        Button detailsButton = new Button("More Details →");
        stylePrimaryButton(detailsButton);
        detailsButton.setOnAction(event -> onShowForecast.run());

        content.getChildren().addAll(sectionLabel, graphicCard, temperatureBox, summaryCard, detailCard, instructionLabel, detailsButton);
        return content;
    }

    @Override
    protected String getSceneTitle() {
        return "Chicago Weather App";
    }

    @Override
    protected String getSceneSubtitle() {
        return "Current conditions from the National Weather Service";
    }

    @Override
    protected WeatherSnapshot getThemeSnapshot() {
        return snapshot;
    }

    @Override
    protected double getSceneWidth() {
        return 760;
    }

    @Override
    protected double getSceneHeight() {
        return 760;
    }
}
