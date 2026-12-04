package pixelart;

public class PixelArtEditor {
    public static final int GRID_SIZE = 8;

    private final int[][] pixels = new int[GRID_SIZE][GRID_SIZE];
    private int cursorX;
    private int cursorY;

    public int getCursorX() {
        return cursorX;
    }

    public int getCursorY() {
        return cursorY;
    }

    public int getPixel(int x, int y) {
        return pixels[y][x];
    }

    public void moveCursorUp() {
        cursorY = Math.max(0, cursorY - 1);
    }

    public void moveCursorDown() {
        cursorY = Math.min(GRID_SIZE - 1, cursorY + 1);
    }

    public void moveCursorLeft() {
        cursorX = Math.max(0, cursorX - 1);
    }

    public void moveCursorRight() {
        cursorX = Math.min(GRID_SIZE - 1, cursorX + 1);
    }

    public void togglePixel() {
        pixels[cursorY][cursorX] = 1 - pixels[cursorY][cursorX];
    }

    public String generateJavaCode() {
        StringBuilder code = new StringBuilder("int[][] pixelArt = {\n");
        for (int y = 0; y < GRID_SIZE; y++) {
            code.append("    {");
            for (int x = 0; x < GRID_SIZE; x++) {
                if (x > 0) {
                    code.append(", ");
                }
                code.append(pixels[y][x]);
            }
            code.append(y == GRID_SIZE - 1 ? "}\n" : "},\n");
        }
        return code.append("};").toString();
    }
}
