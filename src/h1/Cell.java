package h1;

public class Cell {
    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

    // Constructor 1: All attributes
    public Cell(int indexRow, int indexCol, boolean alive) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
    }

    // Constructor 2: Without alive status (defaults to false implicitly, or can be set)
    public Cell(int indexRow, int indexCol) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = false; // Default
    }

    // Method: countLivingNeighbors
    public void countLivingNeighbors(Cell[][] gridArray) {
        int rows = gridArray.length;
        int cols = gridArray[0].length;
        int livingCount = 0;

        // Iterate through the 3x3 block surrounding the cell
        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
            for (int colOffset = -1; colOffset <= 1; colOffset++) {
                // Skip the cell itself
                if (rowOffset == 0 && colOffset == 0) {
                    continue;
                }

                int neighborRow = this.indexRow + rowOffset;
                int neighborCol = this.indexCol + colOffset;

                // Check boundaries
                if (neighborRow >= 0 && neighborRow < rows &&
                        neighborCol >= 0 && neighborCol < cols) {
                    if (gridArray[neighborRow][neighborCol].isAlive()) {
                        livingCount++;
                    }
                }
            }
        }

        this.numLivingNeighbors = livingCount;
        decideNextStatus();
    }

    // Method: decideNextStatus
    private void decideNextStatus() {
        if (this.alive) {
            // Rule 1, 2, 4: Alive cell stays alive only with 2 or 3 neighbors
            if (this.numLivingNeighbors == 2 || this.numLivingNeighbors == 3) {
                this.isAliveNextGen = true;
            } else {
                this.isAliveNextGen = false; // Dies from loneliness or overpopulation
            }
        } else {
            // Rule 3: Dead cell becomes alive with exactly 3 neighbors
            if (this.numLivingNeighbors == 3) {
                this.isAliveNextGen = true;
            } else {
                this.isAliveNextGen = false;
            }
        }
    }

    // --- Getters and Setters ---
    public int getIndexRow() { return indexRow; }
    public void setIndexRow(int indexRow) { this.indexRow = indexRow; }

    public int getIndexCol() { return indexCol; }
    public void setIndexCol(int indexCol) { this.indexCol = indexCol; }

    public boolean isAlive() { return alive; }
    public void setAlive(boolean alive) { this.alive = alive; }

    public int getNumLivingNeighbors() { return numLivingNeighbors; }
    public void setNumLivingNeighbors(int numLivingNeighbors) { this.numLivingNeighbors = numLivingNeighbors; }

    public boolean isAliveNextGen() { return isAliveNextGen; }
    public void setAliveNextGen(boolean aliveNextGen) { isAliveNextGen = aliveNextGen; }
}