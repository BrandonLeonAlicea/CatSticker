package com.example.catsticker;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;

public class SillyCat extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Group group = new Group();

        Polygon polygon1 = new Polygon(120.0,  80.0, 120.0, 170.0, 140.0, 160.0);
        polygon1.setFill(Color.YELLOW);

        Polygon polygon2 = new Polygon(240.0, 80.0, 240.0, 170.0, 220.0, 160.0);
        polygon2.setFill(Color.YELLOW);

        Ellipse ellipse = new Ellipse(180,200, 100,50);
        ellipse.setFill(Color.YELLOW);

        //LeftSide

        Line line1 = new Line(120, 185, 60, 180);
        line1.setStrokeWidth(3);
        line1.setStroke(Color.WHITE);

        Line line2 = new Line(120, 195, 50, 195);
        line2.setStrokeWidth(3);
        line2.setStroke(Color.WHITE);

        Line line3 = new Line(120, 205, 60, 210);
        line3.setStrokeWidth(3);
        line3.setStroke(Color.WHITE);

        //RightSide

        Line line4 = new Line(240, 185, 300, 180);
        line4.setStrokeWidth(3);
        line4.setStroke(Color.WHITE);

        Line line5 = new Line(240, 195, 310, 195);
        line5.setStrokeWidth(3);
        line5.setStroke(Color.WHITE);

        Line line6 = new Line(240, 205, 300, 210);
        line6.setStrokeWidth(3);
        line6.setStroke(Color.WHITE);

        //nose
        Line line7 = new Line(170, 215, 190, 215);
        line7.setStrokeWidth(2);
        line7.setStroke(Color.BROWN);

        Line line8 = new Line(180, 205, 180, 215);
        line8.setStrokeWidth(2);
        line8.setStroke(Color.BROWN);

        //eyes
        Circle cir1 = new Circle(160, 190, 12);
        cir1.setFill(Color.GOLD);

        Circle cir3 = new Circle(160, 190,8);
        cir3.setFill(Color.YELLOWGREEN);

        Circle cir4 = new Circle(160, 190,4);
        cir4.setFill(Color.BLACK);

        Circle cir2 = new Circle(195, 190, 12);
        cir2.setFill(Color.GOLD);

        Circle cir5 = new Circle(195, 190,8);
        cir5.setFill(Color.YELLOWGREEN);

        Circle cir6 = new Circle(195, 190,4);
        cir6.setFill(Color.BLACK);



        group.getChildren().addAll(polygon1, polygon2, ellipse, line1, line2, line3, line4, line5, line6, line7, line8, cir1, cir2, cir3, cir4, cir5, cir6);

        //Setup scene
        Scene scene = new Scene(group, 400, 400, Color.SKYBLUE);
        stage.setScene(scene);
        stage.setTitle("Brandon's SillyCat");
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }





}
