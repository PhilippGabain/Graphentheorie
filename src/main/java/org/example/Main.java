package org.example;

import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Button button = new Button("Click me");

        // handle button click
        button.setOnAction(e -> System.out.println("Hello JavaFX"));

        StackPane root = new StackPane(button); // center content
        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Simple JavaFX GUI");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args); // start JavaFX runtime
    }
    public void test_dijkstra() {
        double[][] data = {
                {0, 3, 0, 7, 0},
                {3, 0, 4, 2, 0},
                {0, 4, 0, 5, 6},
                {7, 2, 5, 0, 4},
                {0, 0, 6, 4, 0},
        };

        RealMatrix matrix = new Array2DRowRealMatrix(data);
        Dijkstra dijkstra = new Dijkstra(matrix);
        int scource = 0;
        int destination = 4;
        System.out.println(dijkstra.getPath(scource, destination));
        System.out.println(dijkstra.getPfad_distanz()[destination]);
    }
}