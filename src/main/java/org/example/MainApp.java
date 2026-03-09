package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class MainApp extends Application {
    private static final int ROWS = 10;
    private static final int COLS = 10;
    private static final int BOMBS = 10;

    private MinesweeperGame game;
    private List<Cell> cells = new ArrayList<>();
    private Stage stage;

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        resetGame();
    }

    private void resetGame() {
        game = new MinesweeperGame(ROWS, COLS, BOMBS);
        cells.clear();
        
        Pane root = new Pane();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                Cell cell = new Cell(r, c, game, this::onCellAction);
                cells.add(cell);
                root.getChildren().add(cell);
            }
        }

        Scene scene = new Scene(root, COLS * 30, ROWS * 30);
        stage.setTitle("Campo Fiorito - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    private void onCellAction() {
        for (Cell cell : cells) {
            cell.update();
        }

        if (game.isGameOver()) {
            showEndGameAlert("HAI PERSO! 💥");
            resetGame();
        } else if (game.isGameWon()) {
            showEndGameAlert("HAI VINTO! 🎉");
            resetGame();
        }
    }

    private void showEndGameAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fine Partita");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
