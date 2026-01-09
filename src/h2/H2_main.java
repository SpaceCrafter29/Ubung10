package h2;

public class H2_main {
    public static void main(String[] args) {
        // Create a 3x3 board (Example 2 from the task)
        Spielbrett sb = new Spielbrett(3);
        Feld[][] f = sb.getBrett();

        // Fill board manually based on task example
        // Directions:
        // L R L
        // L R U
        // L U U
        // Boese:
        // F T F
        // F T F
        // F F F

        f[0][0] = new Feld(false, 'L'); f[0][1] = new Feld(true, 'R');  f[0][2] = new Feld(false, 'L');
        f[1][0] = new Feld(false, 'L'); f[1][1] = new Feld(true, 'R');  f[1][2] = new Feld(false, 'U');
        f[2][0] = new Feld(false, 'L'); f[2][1] = new Feld(false, 'U'); f[2][2] = new Feld(false, 'U');

        Spielstein stein = new Spielstein(sb, 2, 2); // Start at bottom right

        System.out.println("Start: " + stein.getCurrentRow() + "," + stein.getCurrentCol());

        stein.go(7);

        System.out.println("End: " + stein.getCurrentRow() + "," + stein.getCurrentCol());
        // Expected Logic: (2,2)->(1,2)->(0,2)->(0,1). (0,1) is 'boese' (true), so it stops there.
    }
}