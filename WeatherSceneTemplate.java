package scene;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import model.WeatherSnapshot;

public abstract class WeatherSceneTemplate {
    public final Scene buildScene() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(24));
        root.setBackground(buildBackground());

        VBox mainContent = new VBox(18);
        mainContent.setAlignment(Pos.TOP_CENTER);

        Node header = buildHeader();
        if (header != null) {
            mainContent.getChildren().add(header);
        }

        Node body = buildBody();
        if (body != null) {
            mainContent.getChildren().add(body);
        }

        Node footer = buildFooter();
        if (footer != null) {
            mainContent.getChildren().add(footer);
        }

        root.setCenter(mainContent);
        configureRoot(root, mainContent);
        return new Scene(root, getSceneWidth(), getSceneHeight());
    }

    protected Node buildHeader() {
        VBox titleBox = new VBox(4);
        titleBox.setAlignment(Pos.CENTER_LEFT);

        Label titleLabel = new Label(getSceneTitle());
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        Label subtitleLabel = new Label(getSceneSubtitle());
        subtitleLabel.setFont(Font.font("Arial", 16));
        titleBox.getChildren().addAll(titleLabel, subtitleLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        addIfNotNull(header, createNavigationNode());
        addIfNotNull(header, titleBox);
        addIfNotNull(header, spacer);
        addIfNotNull(header, createHeaderRightNode());
        return header;
    }

    protected void addIfNotNull(Pane pane, Node node) {
        if (node != null) {
            pane.getChildren().add(node);
        }
    }

    protected Node createNavigationNode() {
        return null;
    }

    protected Node createHeaderRightNode() {
        return null;
    }

    protected Node buildFooter() {
        return null;
    }

    protected Background buildBackground() {
        WeatherSnapshot theme = getThemeSnapshot();
        if (theme == null) {
            return solidBackground("#D9EAF7");
        }

        String forecastText = theme.getShortForecast().toLowerCase();
        Color top;
        Color bottom;

        if (forecastText.contains("snow")) {
            top = Color.web("#DCE8F7");
            bottom = Color.web("#F8FBFF");
        } else if (forecastText.contains("rain") || forecastText.contains("shower") || forecastText.contains("storm")) {
            top = Color.web("#A9C6D9");
            bottom = Color.web("#E8EEF5");
        } else if (forecastText.contains("cloud") || forecastText.contains("fog") || forecastText.contains("haze")) {
            top = Color.web("#CAD3DD");
            bottom = Color.web("#EEF2F5");
        } else if (theme.isDaytime()) {
            top = Color.web("#87CEEB");
            bottom = Color.web("#FFF4C2");
        } else {
            top = Color.web("#213555");
            bottom = Color.web("#4F709C");
        }

        return new Background(new BackgroundFill(
                new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, top), new Stop(1, bottom)),
                CornerRadii.EMPTY,
                Insets.EMPTY));
    }

    protected Background solidBackground(String color) {
        return new Background(new BackgroundFill(Color.web(color), CornerRadii.EMPTY, Insets.EMPTY));
    }

    protected StackPane createCard() {
        StackPane card = new StackPane();
        card.setPadding(new Insets(18));
        card.setBackground(new Background(new BackgroundFill(Color.rgb(255,255,255,0.80), new CornerRadii(20), Insets.EMPTY)));
        card.setBorder(new Border(new BorderStroke(Color.rgb(255,255,255,0.55), BorderStrokeStyle.SOLID,
                new CornerRadii(20), new BorderWidths(1.2))));
        return card;
    }

    protected VBox createInfoCard(String title, String text) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(16));
        card.setBackground(new Background(new BackgroundFill(Color.rgb(255,255,255,0.82), new CornerRadii(18), Insets.EMPTY)));
        Label heading = new Label(title);
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        Label content = new Label(text);
        content.setFont(Font.font("Arial", 14));
        content.setWrapText(true);
        card.getChildren().addAll(heading, content);
        return card;
    }

    protected Label createTableCell(String text, boolean header) {
        Label label = new Label(text);
        label.setWrapText(true);
        label.setMaxWidth(Double.MAX_VALUE);
        label.setMinWidth(120);
        label.setPadding(new Insets(10));
        label.setAlignment(Pos.CENTER);
        label.setBackground(new Background(new BackgroundFill(
                header ? Color.rgb(33, 83, 117, 0.95) : Color.rgb(255,255,255,0.88),
                new CornerRadii(10), Insets.EMPTY)));
        label.setTextFill(header ? Color.WHITE : Color.BLACK);
        label.setFont(Font.font("Arial", header ? FontWeight.BOLD : FontWeight.NORMAL, 14));
        return label;
    }

    protected void stylePrimaryButton(Button button) {
        button.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        button.setStyle("-fx-background-color: #215375; -fx-text-fill: white; -fx-background-radius: 16; -fx-padding: 10 18 10 18;");
    }

    protected void styleSecondaryButton(Button button) {
        button.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        button.setStyle("-fx-background-color: rgba(255,255,255,0.85); -fx-text-fill: #1B2A41; -fx-background-radius: 16; -fx-padding: 10 18 10 18;");
    }

    protected StackPane createWeatherGraphic(WeatherSnapshot snapshot) {
        StackPane pane = new StackPane();
        pane.setPrefSize(180, 140);
        if (snapshot == null) {
            pane.getChildren().add(createSunGraphic());
            return pane;
        }
        String forecastText = snapshot.getShortForecast().toLowerCase();
        if (forecastText.contains("rain") || forecastText.contains("shower") || forecastText.contains("storm")) {
            pane.getChildren().add(createRainGraphic());
        } else if (forecastText.contains("snow")) {
            pane.getChildren().add(createSnowGraphic());
        } else if (forecastText.contains("cloud") || forecastText.contains("fog") || forecastText.contains("haze")) {
            pane.getChildren().add(createCloudGraphic(snapshot.isDaytime()));
        } else if (snapshot.isDaytime()) {
            pane.getChildren().add(createSunGraphic());
        } else {
            pane.getChildren().add(createMoonGraphic());
        }
        return pane;
    }

    private Pane createSunGraphic() {
        Pane pane = new Pane();
        Circle sun = new Circle(90, 65, 34, Color.GOLD);
        pane.getChildren().add(sun);
        for (int i = 0; i < 8; i++) {
            double angle = i * Math.PI / 4.0;
            double sx = 90 + Math.cos(angle) * 42;
            double sy = 65 + Math.sin(angle) * 42;
            double ex = 90 + Math.cos(angle) * 58;
            double ey = 65 + Math.sin(angle) * 58;
            Line ray = new Line(sx, sy, ex, ey);
            ray.setStroke(Color.GOLDENROD);
            ray.setStrokeWidth(4);
            pane.getChildren().add(ray);
        }
        return pane;
    }

    private Pane createMoonGraphic() {
        Pane pane = new Pane();
        Circle moon = new Circle(92, 62, 32, Color.WHITESMOKE);
        Circle cutout = new Circle(108, 54, 28, Color.web("#4F709C"));
        pane.getChildren().addAll(moon, cutout);
        return pane;
    }

    private Pane createCloudGraphic(boolean daytime) {
        Pane pane = new Pane();
        if (daytime) {
            Circle sun = new Circle(58, 48, 22, Color.GOLD);
            pane.getChildren().add(sun);
        }
        Circle c1 = new Circle(80, 78, 24, Color.LIGHTGRAY);
        Circle c2 = new Circle(110, 72, 28, Color.GAINSBORO);
        Circle c3 = new Circle(138, 80, 22, Color.LIGHTGRAY);
        Rectangle base = new Rectangle(65, 78, 95, 28);
        base.setArcWidth(16);
        base.setArcHeight(16);
        base.setFill(Color.GAINSBORO);
        pane.getChildren().addAll(c1, c2, c3, base);
        return pane;
    }

    private Pane createRainGraphic() {
        Pane pane = createCloudGraphic(true);
        for (int i = 0; i < 5; i++) {
            Line drop = new Line(76 + i * 18, 110, 68 + i * 18, 132);
            drop.setStroke(Color.DODGERBLUE);
            drop.setStrokeWidth(3);
            pane.getChildren().add(drop);
        }
        return pane;
    }

    private Pane createSnowGraphic() {
        Pane pane = createCloudGraphic(false);
        for (int i = 0; i < 4; i++) {
            Label snow = new Label("✻");
            snow.setTextFill(Color.DEEPSKYBLUE);
            snow.setFont(Font.font(18));
            snow.setLayoutX(74 + i * 20);
            snow.setLayoutY(108 + (i % 2) * 10);
            pane.getChildren().add(snow);
        }
        return pane;
    }

    protected void configureRoot(BorderPane root, VBox content) {
        // hook for subclasses
    }

    protected abstract Node buildBody();
    protected abstract String getSceneTitle();
    protected abstract String getSceneSubtitle();
    protected abstract WeatherSnapshot getThemeSnapshot();
    protected abstract double getSceneWidth();
    protected abstract double getSceneHeight();
}
