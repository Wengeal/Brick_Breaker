package no.uib.inf101.grid;

import java.awt.Color;

/**
 * A basic implementation of a 2D color grid
 */
public class Grid implements IGrid {
    private final int rows;
    private final int cols;
    private final Color[][] cellColors;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.cellColors = new Color[rows][cols];
        fill(Color.PINK); // default background color
    }
    
    @Override
    public void fill(Color color) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cellColors[r][c] = color;
            }
        }
    }

    @Override
    public void setCellColor(CellPosition pos, Color color) {
        if (isInBounds(pos)) {
            cellColors[pos.row()][pos.col()] = color;
        }
    }

    @Override
    public Color getCellColor(CellPosition pos) {
        if (isInBounds(pos)) {
            Color color = cellColors[pos.row()][pos.col()];
            return (color != null) ? color : Color.PINK; // fallback to pink
        }
        return Color.PINK; // fallback for out-of-bounds
    }

    @Override
    public int getRows() {
        return rows;
    }

    @Override
    public int getCols() {
        return cols;
    }

    private boolean isInBounds(CellPosition pos) {
        return pos.row() >= 0 && pos.row() < rows &&
               pos.col() >= 0 && pos.col() < cols;
    }
}

