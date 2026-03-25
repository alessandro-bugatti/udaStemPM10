package net.imparando.udastempm10;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ChartApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("chart-view.fxml"));
        Scene scene = new Scene(loader.load(), 800, 600);

        ChartController controller = loader.getController();

        scene.setOnKeyPressed(controller::handleKey);

        stage.setTitle("LineChart Demo");
        stage.setScene(scene);
        stage.show();
    }
}