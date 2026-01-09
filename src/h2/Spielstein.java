package h2;

public class Spielstein {
    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }

    private boolean movesOut() {
        // Check if the current field's direction would push the piece out of bounds
        Feld currentFeld = brett.getBrett()[currentRow][currentCol];
        char dir = currentFeld.getDirection();
        int maxIndex = brett.getDim() - 1;

        if (dir == 'U' && currentRow == 0) return true;
        if (dir == 'D' && currentRow == maxIndex) return true;
        if (dir == 'L' && currentCol == 0) return true;
        if (dir == 'R' && currentCol == maxIndex) return true;

        return false;
    }

    public void go(int n) {
        for (int i = 0; i < n; i++) {
            // Check bounds just in case (though logic should prevent valid moves out)
            if (currentRow < 0 || currentRow >= brett.getDim() ||
                    currentCol < 0 || currentCol >= brett.getDim()) {
                break;
            }

            Feld currentFeld = brett.getBrett()[currentRow][currentCol];

            // If the field is "boese", the piece stays put (consumes the step, but doesn't move)
            if (currentFeld.isBoese()) {
                continue;
            }

            // Determine intended move
            char dir = currentFeld.getDirection();
            int nextRow = currentRow;
            int nextCol = currentCol;

            switch (dir) {
                case 'U': nextRow--; break;
                case 'D': nextRow++; break;
                case 'L': nextCol--; break;
                case 'R': nextCol++; break;
            }

            // Validate Move:
            // "Sollte der Spielstein... auf ein Feld ziehen müssen, das nicht existiert... verbleibt er"
            if (nextRow >= 0 && nextRow < brett.getDim() &&
                    nextCol >= 0 && nextCol < brett.getDim()) {
                // Move is valid
                this.currentRow = nextRow;
                this.currentCol = nextCol;
            }
            // Else: Move is invalid (out of bounds), position remains unchanged.
        }
    }

    // --- Getters and Setters ---
    public int getCurrentRow() { return currentRow; }
    public void setCurrentRow(int currentRow) { this.currentRow = currentRow; }

    public int getCurrentCol() { return currentCol; }
    public void setCurrentCol(int currentCol) { this.currentCol = currentCol; }

    public Spielbrett getBrett() { return brett; }
    public void setBrett(Spielbrett brett) { this.brett = brett; }
}