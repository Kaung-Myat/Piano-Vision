package com.musicfamily;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.List;

public class PianoApp extends Application {

    private VisionService visionService;
    private MusicService musicService;
    private String currentFamily = "C Major";
    private boolean[] fingerActiveState = new boolean[5];

    @Override
    public void start(Stage stage) {
        // Start the Network Listener Thread
        visionService = new VisionService();
        new Thread(visionService).start();

        musicService = new MusicService();

        BorderPane root = new BorderPane();
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        ComboBox<String> familySelector = new ComboBox<>();
        familySelector.getItems().addAll("C Major", "A Minor", "G Major");
        familySelector.setValue(currentFamily);
        familySelector.setOnAction(e -> currentFamily = familySelector.getValue());

        HBox toolbar = new HBox(10, familySelector);
        root.setTop(toolbar);
        root.setCenter(canvas);

        new AnimationTimer() {
            @Override
            public void handle(long now) {
                render(gc);
            }
        }.start();

        stage.setTitle("Java AI Piano");
        stage.setScene(new Scene(root));
        stage.show();
    }

    private void render(GraphicsContext gc) {
        // Clear Screen (Black Background)
        gc.setFill(Color.BLACK);
        gc.fillRect(0,0, 800, 600);

        // Draw Trigger Line
        double lineY = 300;
        gc.setStroke(Color.CYAN);
        gc.setLineWidth(3);
        gc.strokeLine(0, lineY, 800, lineY);
        gc.setFill(Color.WHITE);
        gc.fillText("--- TRIGGER LINE (Move fingers below to play) ---", 10, lineY - 10);

        List<VisionService.Point> fingers = visionService.getFingers();
        String[] notes = musicService.getNotesForFamily(currentFamily);

        for (int i = 0; i < fingers.size(); i++) {
            if (i >= notes.length) break;

            VisionService.Point p = fingers.get(i);


            double x = p.x * (800.0 / 640.0); // Simple scaling assuming webcam is 640
            double y = p.y * (600.0 / 480.0);

            // Draw Finger
            gc.setFill(Color.YELLOW);
            gc.fillOval(x-15, y-15, 30, 30);
            gc.setFill(Color.WHITE);
            gc.fillText("F" + i, x, y-20); // F0=Thumb, F4=Pinky

            // Trigger Logic
            if (y > lineY) {
                if (!fingerActiveState[i]) {
                    musicService.playNote(currentFamily, i);
                    fingerActiveState[i] = true;

                    // Visual Flash
                    gc.setFill(Color.LIMEGREEN);
                    gc.fillOval(x-20, y-20, 40, 40);
                    gc.fillText(notes[i] + " PLAYING!", x, y+40);
                }
            } else {
                fingerActiveState[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}