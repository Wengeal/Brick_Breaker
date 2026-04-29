package no.uib.inf101.grid;

import java.awt.Color;

/**
 * Interface for grid-like behavior
 */
public interface IGrid {
    int getRows();
    int getCols();
    Color getCellColor(CellPosition pos);

    void setCellColor(CellPosition pos, Color color);

    void fill(Color color);
}

