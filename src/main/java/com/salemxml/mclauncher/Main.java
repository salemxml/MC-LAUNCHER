package com.salemxml.mclauncher;

import javafx.application.Application;
import javafx.stage.Stage;
import com.salemxml.mclauncher.ui.MainWindow;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        MainWindow window = new MainWindow();
        window.show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
