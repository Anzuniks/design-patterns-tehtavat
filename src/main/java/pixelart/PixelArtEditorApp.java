package pixelart;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pixelart.command.Command;
import pixelart.command.GenerateCodeCommand;
import pixelart.command.MoveCursorDownCommand;
import pixelart.command.MoveCursorLeftCommand;
import pixelart.command.MoveCursorRightCommand;
import pixelart.command.MoveCursorUpCommand;
import pixelart.command.TogglePixelCommand;

public class PixelArtEditorApp extends Application {
    private static final double CELL_SIZE = 48;

    private final PixelArtEditor editor = new PixelArtEditor();
    private final Region[][] cells = new Region[PixelArtEditor.GRID_SIZE][PixelArtEditor.GRID_SIZE];
    private Label cursorPosition;

    @Override
    public void start(Stage stage) {
        GridPane grid = createGrid();
        cursorPosition = new Label();
        refreshGrid();
        Button createCode = new Button("Create Code");
        createCode.setOnAction(event -> new GenerateCodeCommand(editor).execute());

        VBox root = new VBox(16, new Label("Pixel Art Editor"), grid, cursorPosition, createCode);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24));
        root.setFocusTraversable(true);

        Scene scene = new Scene(root);
        scene.setOnKeyPressed(event -> {
            Command command = commandFor(event.getCode());
            if (command != null) {
                command.execute();
                refreshGrid();
                event.consume();
            }
        });

        stage.setTitle("Pixel Art Editor");
        stage.setScene(scene);
        stage.show();
        root.requestFocus();
    }

    private GridPane createGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(4);
        grid.setVgap(4);
        grid.setAlignment(Pos.CENTER);

        for (int y = 0; y < PixelArtEditor.GRID_SIZE; y++) {
            for (int x = 0; x < PixelArtEditor.GRID_SIZE; x++) {
                Region cell = new Region();
                cell.setPrefSize(CELL_SIZE, CELL_SIZE);
                cells[y][x] = cell;
                grid.add(cell, x, y);
            }
        }
        return grid;
    }

    private Command commandFor(KeyCode keyCode) {
        return switch (keyCode) {
            case UP -> new MoveCursorUpCommand(editor);
            case DOWN -> new MoveCursorDownCommand(editor);
            case LEFT -> new MoveCursorLeftCommand(editor);
            case RIGHT -> new MoveCursorRightCommand(editor);
            case SPACE -> new TogglePixelCommand(editor);
            default -> null;
        };
    }

    private void refreshGrid() {
        for (int y = 0; y < PixelArtEditor.GRID_SIZE; y++) {
            for (int x = 0; x < PixelArtEditor.GRID_SIZE; x++) {
                boolean isCursor = x == editor.getCursorX() && y == editor.getCursorY();
                String color = editor.getPixel(x, y) == 1 ? "#252525" : "#f4f4f4";
                String borderColor = isCursor ? "#e53935" : "#9e9e9e";
                String borderWidth = isCursor ? "3" : "1";
                cells[y][x].setStyle(
                        "-fx-background-color: " + color + ";"
                                + "-fx-border-color: " + borderColor + ";"
                                + "-fx-border-width: " + borderWidth + ";");
            }
        }
        cursorPosition.setText(
                "Cursor: (" + editor.getCursorX() + ", " + editor.getCursorY() + ")");
    }
}
