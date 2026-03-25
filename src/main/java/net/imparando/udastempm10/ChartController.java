package net.imparando.udastempm10;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.input.KeyEvent;

import java.util.Random;

public class ChartController {

    @FXML
    private LineChart<Number, Number> lineChart;

    private XYChart.Series<Number, Number> series;
    private int x = 0;
    private Random random = new Random();


    @FXML
    public void initialize() {
        series = new XYChart.Series<>();
        series.setName("Serie casuale");

        // dati iniziali
        for (int i = 0; i < 10; i++) {
            series.getData().add(new XYChart.Data<>(x++, random.nextInt(50)));
        }

        lineChart.getData().add(series);
    }

    @FXML
    public void handleKey(KeyEvent event) {
        switch (event.getCode()) {
            case A:
                addPoint();
                break;
            case R:
                resetChart();
                break;
            case S:
                addRandomSeries();
                break;
        }
    }

    private void addPoint() {
        series.getData().add(new XYChart.Data<>(x++, random.nextInt(50)));
    }

    private void resetChart() {
        lineChart.getData().clear();
        series = new XYChart.Series<>();
        series.setName("Nuova serie");
        x = 0;
        lineChart.getData().add(series);
    }

    private void addRandomSeries() {
        XYChart.Series<Number, Number> newSeries = new XYChart.Series<>();
        newSeries.setName("Serie extra");

        for (int i = 0; i < 10; i++) {
            newSeries.getData().add(new XYChart.Data<>(i, random.nextInt(50)));
        }

        lineChart.getData().add(newSeries);
    }
}