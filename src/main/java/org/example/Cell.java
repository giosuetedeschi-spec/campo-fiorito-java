package org.example;

import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class Cell extends StackPane {
    private final int r, c;
    private final Rectangle border;
    private final Text text = new Text();
    private final MinesweeperGame game;
    private final Runnable onAction;

    public Cell(int r, int c, MinesweeperGame game, Runnable onAction) {
        this.r = r;
        this.c = c;
        this.game = game;
        this.onAction = onAction;

        border = new Rectangle(30, 30);
        border.setFill(Color.LIGHTGRAY);
        border.setStroke(Color.GRAY);

        text.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
        text.setVisible(false);

        getChildren().addAll(border, text);
        setTranslateX(c * 30);
        setTranslateY(r * 30);

        setOnMouseClicked(e -> {
            if (e.getButton().name().equals("PRIMARY")) {
                game.reveal(r, c);
            } else if (e.getButton().name().equals("SECONDARY")) {
                game.toggleFlag(r, c);
            }
            onAction.run();
        });

        update();
    }

    public void update() {
        MinesweeperGame.CellState state = game.getCell(r, c);

        if (state.revealed) {
            border.setFill(Color.WHITE);
            if (state.type == MinesweeperGame.CellType.BOMB) {
                text.setText("💣");
                text.setFill(Color.BLACK);
                text.setVisible(true);
                border.setFill(Color.RED);
            } else {
                if (state.neighborBombs > 0) {
                    text.setText(String.valueOf(state.neighborBombs));
                    text.setFill(getColorForNumber(state.neighborBombs));
                    text.setVisible(true);
                } else {
                    text.setVisible(false);
                }
            }
        } else {
            if (state.flagged) {
                text.setText("🚩");
                text.setFill(Color.RED);
                text.setVisible(true);
                border.setFill(Color.LIGHTGRAY);
            } else {
                text.setVisible(false);
                border.setFill(Color.LIGHTGRAY);
            }
        }
    }

    private Color getColorForNumber(int n) {
        return switch (n) {
            case 1 -> Color.BLUE;
            case 2 -> Color.GREEN;
            case 3 -> Color.RED;
            case 4 -> Color.PURPLE;
            case 5 -> Color.MAROON;
            case 6 -> Color.TURQUOISE;
            case 7 -> Color.BLACK;
            case 8 -> Color.GRAY;
            default -> Color.BLACK;
        };
    }
}
