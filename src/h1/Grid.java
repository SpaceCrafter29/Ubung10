package h1;

public class Grid {
    private Cell[][] gridArray;

    public Grid(Cell[] Cells, int gridRows, int gridCols) {
        // Initialize the array
        this.gridArray = new Cell[gridRows][gridCols];

        // Create Cell objects for every position in the grid
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridCols; c++) {
                gridArray[r][c] = new Cell(r, c, false);
            }
        }

        // Set specific cells to alive based on input array
        if (Cells != null) {
            for (Cell c : Cells) {
                int r = c.getIndexRow();
                int col = c.getIndexCol();
                // Check if the input cell is within the bounds of this grid
                if (r >= 0 && r < gridRows && col >= 0 && col < gridCols) {
                    gridArray[r][col].setAlive(true);
                }
            }
        }

        // Calculate initial neighbor counts and next states
        updateAllNeighbors();
    }

    // Updates neighbors and nextGen status for the whole grid
    // Helper method to avoid code duplication
    private void updateAllNeighbors() {
        for (int r = 0; r < gridArray.length; r++) {
            for (int c = 0; c < gridArray[0].length; c++) {
                gridArray[r][c].countLivingNeighbors(gridArray);
            }
        }
    }

    public void computeNextGen() {
        // 1. Apply the pre-calculated next state to the current state
        for (int r = 0; r < gridArray.length; r++) {
            for (int c = 0; c < gridArray[0].length; c++) {
                Cell cell = gridArray[r][c];
                cell.setAlive(cell.isAliveNextGen());
            }
        }

        // 2. Prepare for the *following* generation by recalculating neighbors based on new state
        updateAllNeighbors();
    }

    public void computeGeneration(int n) {
        for (int i = 0; i < n; i++) {
            computeNextGen();
        }
    }

    // --- Getters and Setters ---
    public Cell[][] getGridArray() { return gridArray; }
    public void setGridArray(Cell[][] gridArray) { this.gridArray = gridArray; }
}