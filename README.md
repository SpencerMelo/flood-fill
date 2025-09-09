# Flood Fill

A JavaFX application that demonstrates the flood fill algorithm using custom data structures. This tool allows users to load images and perform flood fill operations by clicking on pixels, with real-time visualization of the filling process.

## What is it?

This project implements a flood fill algorithm (similar to the paint bucket tool in image editors) using JavaFX for the graphical interface. The application features:

- **Interactive Image Loading**: Choose images from your file system
- **Visual Flood Fill**: Click anywhere on an image to fill connected areas of the same color
- **Animated Processing**: Watch the flood fill algorithm work in real-time with batched pixel processing
- **Custom Data Structures**: Uses custom implementations of Queue and Stack data structures

## Features

- Load PNG and JPG images through a file chooser dialog
- Click-to-fill functionality with red color filling
- Animated visualization showing the flood fill process
- Custom Queue and Stack implementations
- Coordinate mapping for images larger than the display area (500x500)

## Requirements

To run this application, you need:

- **Java 20** or higher
- **Maven 3.6+** for building and running the project

## How to Run

1. **Run the application**
   ```bash
   mvn clean javafx:run
   ```

## How to Use

1. **Launch the application** using the method above
2. **Load an image** by clicking the "Choose Image..." button and selecting a PNG or JPG file
3. **Click anywhere on the image** to start the flood fill process
4. **Watch the animation** as the algorithm fills connected pixels of the same color with red

## Project Structure

```
src/main/java/com/org/ds/floodfill/
├── Main.java                   # Main JavaFX application class
├── structure/
│   ├── Node.java               # Generic node class for data structures
│   ├── Queue.java              # Custom queue implementation
│   └── Stack.java              # Custom stack implementation
└── module-info.java            # Java module configuration
```

## Technical Details

- **Algorithm**: Breadth-First Search (BFS) flood fill
- **Data Structure**: Custom Queue implementation
- **Animation**: JavaFX Timeline with configurable batch processing
- **Image Handling**: WritableImage with PixelReader/PixelWriter
- **Coordinate Mapping**: Automatic scaling for images larger than display area

## Configuration

The application includes configurable parameters in `Main.java`:

- `BATCH_SIZE = 50`: Number of pixels processed per animation frame
- `DELAY = 0.1`: Delay between animation frames (in milliseconds)
- Display size: 500x500 pixels (images are scaled to fit)

## Future Enhancements

- Implement Stack-based flood fill (Depth-First Search)
- Implement the dropdown functionality to switch between Queue and Stack algorithms

## Example

Here's an example of the application in action:

![Flood Fill Example](./flood-fill.gif)
