package h1;

public class H1_main {
    public static void main(String[] args) {
        // Example setup from task
        Cell[] startCells = {
                new Cell(0, 4, true),
                new Cell(1, 1, true),
                new Cell(2, 2, true),
                new Cell(2, 3, true),
                new Cell(3, 1, true),
                new Cell(3, 2, true)
        };

        // Create 4x5 grid
        Grid game = new Grid(startCells, 4, 5);

        System.out.println("Generation 0:");
        printGrid(game);

        game.computeGeneration(1);
        System.out.println("\nGeneration 1:");
        printGrid(game);

        game.computeGeneration(1); // Advances to Gen 2
        System.out.println("\nGeneration 2:");
        printGrid(game);
    }

    // Helper to visualize in console
    private static void printGrid(Grid g) {
        Cell[][] grid = g.getGridArray();
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                System.out.print(grid[r][c].isAlive() ? "1 " : "0 ");
            }
            System.out.println();
        }
    }
}