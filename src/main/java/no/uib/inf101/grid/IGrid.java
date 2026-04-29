package no.uib.inf101.grid;

import java.awt.Color;


/**
 * Represents a 2D grid of colors.
 * Provides methods for accessing and modifying individual cells.
 */

public interface IGrid {

    /**
     * Fills the entire grid with a given color.
     *
     * @param color the color to fill the grid with
     */
    void fill(Color color);

    /**
     * Sets the color of a specific cell in the grid.
     *
     * @param pos   the position of the cell
     * @param color the color to set
     */
    void setCellColor(CellPosition pos, Color color);

    /**
     * Returns the color of a specific cell.
     *
     * @param pos the position of the cell
     * @return the color of the cell
     */
    Color getCellColor(CellPosition pos);

    /**
     * @return number of rows in the grid
     */
    int getRows();

    /**
     * @return number of columns in the grid
     */
    int getCols();
}