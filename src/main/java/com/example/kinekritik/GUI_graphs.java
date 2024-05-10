package com.example.kinekritik;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;


public class GUI_graphs {
    private Stage stage = new Stage();
    private BorderPane pane = new BorderPane();

    private PieChart pieChart1;
    private PieChart pieChart2;
    private PieChart pieChart3;

    public GUI_graphs(){
        stage.setTitle("Pie Charts");
        pane.setMinSize(800, 600);
        pane.setStyle("-fx-background-color:#cdc9c9 ;");

        // Initialize PieCharts
        pieChart1 = createPieChart("Pie Chart 1", 200, 200);
        pieChart2 = createPieChart("Pie Chart 2", 200, 200);
        pieChart3 = createPieChart("Pie Chart 3", 200, 200);

        Scene scene = new Scene(pane, 800, 600);
        stage.setScene(scene);
    }

    public void show() {
        stage.show();
    }

    public void close() {
        stage.close();
    }

    public void showPieChart1() {
        VBox chartContainer = new VBox(pieChart1);
        pane.setCenter(chartContainer);
    }

    public void showPieChart2() {
        VBox chartContainer = new VBox(pieChart2);
        pane.setCenter(chartContainer);
    }

    public void showPieChart3() {
        VBox chartContainer = new VBox(pieChart3);
        pane.setCenter(chartContainer);
    }

    private PieChart createPieChart(String title, double width, double height) {
        PieChart chart = new PieChart();
        chart.setTitle(title);
        chart.setPrefSize(width, height);
        return chart;
    }

}
