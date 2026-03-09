package org.example;

import java.util.Random;

public class MinesweeperGame {
    private final int rows;
    private final int cols;
    private final int bombCount;
    private final CellState[][] grid;
    private boolean gameOver = false;
    private boolean gameWon = false;

    public enum CellType {
        EMPTY, BOMB
    }

    public static class CellState {
        public final int x, y;
        public CellType type = CellType.EMPTY;
        public int neighborBombs = 0;
        public boolean revealed = false;
        public boolean flagged = false;

        public CellState(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public MinesweeperGame(int rows, int cols, int bombCount) {
        this.rows = rows;
        this.cols = cols;
        this.bombCount = bombCount;
        this.grid = new CellState[rows][cols];
        initialize();
    }

    private void initialize() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = new CellState(r, c);
            }
        }
        placeBombs();
        calculateNeighbors();
    }

    private void placeBombs() {
        Random random = new Random();
        int placed = 0;
        while (placed < bombCount) {
            int r = random.nextInt(rows);
            int c = random.nextInt(cols);
            if (grid[r][c].type != CellType.BOMB) {
                grid[r][c].type = CellType.BOMB;
                placed++;
            }
        }
    }

    private void calculateNeighbors() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c].type == CellType.BOMB) continue;
                int count = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int nr = r + dr;
                        int nc = c + dc;
                        if (isValid(nr, nc) && grid[nr][nc].type == CellType.BOMB) {
                            count++;
                        }
                    }
                }
                grid[r][c].neighborBombs = count;
            }
        }
    }

    private boolean isValid(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    public CellState getCell(int r, int c) {
        return grid[r][c];
    }

    public void reveal(int r, int c) {
        if (gameOver || gameWon || !isValid(r, c) || grid[r][c].revealed || grid[r][c].flagged) return;

        CellState cell = grid[r][c];
        cell.revealed = true;

        if (cell.type == CellType.BOMB) {
            gameOver = true;
            return;
        }

        if (cell.neighborBombs == 0) {
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    reveal(r + dr, c + dc);
                }
            }
        }

        checkWin();
    }

    public void toggleFlag(int r, int c) {
        if (gameOver || gameWon || !isValid(r, c) || grid[r][c].revealed) return;
        grid[r][c].flagged = !grid[r][c].flagged;
    }

    private void checkWin() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c].type == CellType.EMPTY && !grid[r][c].revealed) {
                    return;
                }
            }
        }
        gameWon = true;
    }

    public boolean isGameOver() { return gameOver; }
    public boolean isGameWon() { return gameWon; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
}
