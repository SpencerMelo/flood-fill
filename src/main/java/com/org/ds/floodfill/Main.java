package com.org.ds.floodfill;

import com.org.ds.floodfill.structure.Queue;
import java.io.File;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.image.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application {

    private static final int BATCH_SIZE = 50;
    private static final double DELAY = 0.1;

    private WritableImage image;
    private ImageView imageView;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        BorderPane body = new BorderPane();
        HBox headerSection = buildHeader(stage);
        StackPane imageSection = buildImageViewer();

        body.setCenter(imageSection);
        body.setTop(headerSection);

        Scene scene = new Scene(body, 1024, 768);
        stage.setScene(scene);
        stage.show();
    }

    private HBox buildHeader(Stage stage) {
        // Create the dropdown to select the structure
        ComboBox<String> dropdown = new ComboBox<>();
        dropdown.getItems().addAll("Stack", "Queue");
        dropdown.setPromptText("Select the DS...");

        // Create the button to select the image from the Filesystem
        Button chooseBtn = new Button("Choose Image...");
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select an image");
        chooser
            .getExtensionFilters()
            .addAll(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
            );

        // Create the handler to open the File chooser when button is clicked
        chooseBtn.setOnAction(e -> {
            File file = chooser.showOpenDialog(stage);
            if (file != null) {
                Image selectedImage = new Image(file.toURI().toString(), false);

                image = new WritableImage(
                    selectedImage.getPixelReader(),
                    (int) selectedImage.getWidth(),
                    (int) selectedImage.getHeight()
                );

                imageView.setImage(image);
                imageView.setFitWidth(500);
                imageView.setFitHeight(500);
            }
        });

        // Add both dropdown and button to the header box
        HBox header = new HBox(8, chooseBtn, dropdown);
        header.setPadding(new Insets(10));
        return header;
    }

    private StackPane buildImageViewer() {
        imageView = new ImageView();
        imageView.setOnMouseClicked(event -> {
            if (image != null) {
                double x = event.getX();
                double y = event.getY();

                // Convert screen coordinates to image coordinates, for images greater than 500x500
                int imageX = (int) ((x / imageView.getFitWidth()) * image.getWidth());
                int imageY = (int) ((y / imageView.getFitHeight()) * image.getHeight());

                Color targetColor = image.getPixelReader().getColor(imageX, imageY);

                fill(
                    imageX,
                    imageY,
                    0,
                    (int) image.getWidth() - 1,
                    0,
                    (int) image.getHeight() - 1,
                    targetColor,
                    Color.RED
                );
            }
        });

        // Add imageview to the center box
        StackPane center = new StackPane(imageView);
        center.setPadding(new Insets(0));
        return center;
    }

    // Through BFS, fill the image with the given color.
    public void fill(
        int x,
        int y,
        int minX,
        int maxX,
        int minY,
        int maxY,
        Color targetColor,
        Color fillColor
    ) {
        Queue<int[]> queue = new Queue<>();
        queue.enqueue(new int[] { x, y });

        // Initialize a visited array to avoid revisiting pixels
        boolean[][] visited = new boolean[(int) image.getWidth()][(int) image.getHeight()];

        PixelWriter pixelWriter = image.getPixelWriter();

        // Create Timeline for animated BFS
        Timeline timeline = new Timeline();
        timeline.setCycleCount(Timeline.INDEFINITE);

        KeyFrame keyFrame = new KeyFrame(Duration.millis(DELAY), e -> {
            if (queue.isEmpty()) {
                timeline.stop();
                return;
            }

            for (int i = 0; i < BATCH_SIZE && !queue.isEmpty(); i++) {
                int[] current = queue.dequeue();
                int cx = current[0];
                int cy = current[1];

                Color currentColor;

                try {
                    currentColor = image.getPixelReader().getColor(cx, cy);
                } catch (Exception exception) {
                    currentColor = null;
                }

                if (
                    cx >= minX &&
                    cx <= maxX &&
                    cy >= minY &&
                    cy <= maxY &&
                    !visited[cx][cy] &&
                    targetColor.equals(currentColor)
                ) {
                    visited[cx][cy] = true;

                    // Change the color of the current pixel
                    pixelWriter.setColor(cx, cy, fillColor);

                    // Add neighboring pixels (top, bottom, right, left)
                    queue.enqueue(new int[] { cx + 1, cy });
                    queue.enqueue(new int[] { cx - 1, cy });
                    queue.enqueue(new int[] { cx, cy + 1 });
                    queue.enqueue(new int[] { cx, cy - 1 });
                }
            }

            imageView.setImage(image);
        });

        timeline.getKeyFrames().add(keyFrame);
        timeline.play();
    }
}
