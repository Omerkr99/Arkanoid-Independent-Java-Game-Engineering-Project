package Fonts;
import Engine.DrawSurface;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.paint.Color;

public class PixelFont {

    // ===== תווים שמורים ===== //
    private static final Map<Character, int[][]> FONT = new HashMap<>();

    static {

        // ===== A =====
        FONT.put('A', new int[][]{
                {0,1,1,1,0},
                {1,0,0,0,1},
                {1,1,1,1,1},
                {1,0,0,0,1},
                {1,0,0,0,1}
        });

        // ===== B =====
        FONT.put('B', new int[][]{
                {1,1,1,1,0},
                {1,0,0,0,1},
                {1,1,1,1,0},
                {1,0,0,0,1},
                {1,1,1,1,0}
        });

        // ===== C =====
        FONT.put('C', new int[][]{
                {0,1,1,1,1},
                {1,0,0,0,0},
                {1,0,0,0,0},
                {1,0,0,0,0},
                {0,1,1,1,1}
        });

        // ===== D =====
        FONT.put('D', new int[][]{
                {1,1,1,1,0},
                {1,0,0,0,1},
                {1,0,0,0,1},
                {1,0,0,0,1},
                {1,1,1,1,0}
        });

        // ===== E =====
        FONT.put('E', new int[][]{
                {1,1,1,1,1},
                {1,0,0,0,0},
                {1,1,1,1,0},
                {1,0,0,0,0},
                {1,1,1,1,1}
        });

        // ===== F =====
        FONT.put('F', new int[][]{
                {1,1,1,1,1},
                {1,0,0,0,0},
                {1,1,1,1,0},
                {1,0,0,0,0},
                {1,0,0,0,0}
        });

        // ===== G =====
        FONT.put('G', new int[][]{
                {0,1,1,1,1},
                {1,0,0,0,0},
                {1,0,1,1,1},
                {1,0,0,0,1},
                {0,1,1,1,1}
        });

        // ===== H =====
        FONT.put('H', new int[][]{
                {1,0,0,0,1},
                {1,0,0,0,1},
                {1,1,1,1,1},
                {1,0,0,0,1},
                {1,0,0,0,1}
        });

        // ===== I =====
        FONT.put('I', new int[][]{
                {1,1,1},
                {0,1,0},
                {0,1,0},
                {0,1,0},
                {1,1,1}
        });

        // ===== J =====
        FONT.put('J', new int[][]{
                {1,1,1,1},
                {0,0,0,1},
                {0,0,0,1},
                {1,0,0,1},
                {0,1,1,0}
        });

        // ===== K =====
        FONT.put('K', new int[][]{
                {1,0,0,1},
                {1,0,1,0},
                {1,1,0,0},
                {1,0,1,0},
                {1,0,0,1}
        });

        // ===== L =====
        FONT.put('L', new int[][]{
                {1,0,0,0},
                {1,0,0,0},
                {1,0,0,0},
                {1,0,0,0},
                {1,1,1,1}
        });

        // ===== M =====
        FONT.put('M', new int[][]{
                {1,0,0,0,1},
                {1,1,0,1,1},
                {1,0,1,0,1},
                {1,0,0,0,1},
                {1,0,0,0,1}
        });

        // ===== N =====
        FONT.put('N', new int[][]{
                {1,0,0,0,1},
                {1,1,0,0,1},
                {1,0,1,0,1},
                {1,0,0,1,1},
                {1,0,0,0,1}
        });

        // ===== O =====
        FONT.put('O', new int[][]{
                {0,1,1,1,0},
                {1,0,0,0,1},
                {1,0,0,0,1},
                {1,0,0,0,1},
                {0,1,1,1,0}
        });

        // ===== P =====
        FONT.put('P', new int[][]{
                {1,1,1,1},
                {1,0,0,1},
                {1,1,1,1},
                {1,0,0,0},
                {1,0,0,0}
        });

        // ===== Q =====
        FONT.put('Q', new int[][]{
                {0,1,1,1,0},
                {1,0,0,0,1},
                {1,0,0,0,1},
                {1,0,1,0,1},
                {0,1,1,1,1}
        });

        // ===== R =====
        FONT.put('R', new int[][]{
                {1,1,1,1},
                {1,0,0,1},
                {1,1,1,1},
                {1,0,1,0},
                {1,0,0,1}
        });

        // ===== S =====
        FONT.put('S', new int[][]{
                {0,1,1,1,1},
                {1,0,0,0,0},
                {0,1,1,1,0},
                {0,0,0,0,1},
                {1,1,1,1,0}
        });

        // ===== T =====
        FONT.put('T', new int[][]{
                {1,1,1,1,1},
                {0,0,1,0,0},
                {0,0,1,0,0},
                {0,0,1,0,0},
                {0,0,1,0,0}
        });

        // ===== U =====
        FONT.put('U', new int[][]{
                {1,0,0,0,1},
                {1,0,0,0,1},
                {1,0,0,0,1},
                {1,0,0,0,1},
                {0,1,1,1,0}
        });

        // ===== V =====
        FONT.put('V', new int[][]{
                {1,0,0,0,1},
                {1,0,0,0,1},
                {1,0,0,0,1},
                {0,1,0,1,0},
                {0,0,1,0,0}
        });

        // ===== W =====
        FONT.put('W', new int[][]{
                {1,0,0,0,1},
                {1,0,0,0,1},
                {1,0,1,0,1},
                {1,1,0,1,1},
                {1,0,0,0,1}
        });

        // ===== X =====
        FONT.put('X', new int[][]{
                {1,0,0,0,1},
                {0,1,0,1,0},
                {0,0,1,0,0},
                {0,1,0,1,0},
                {1,0,0,0,1}
        });

        // ===== Y =====
        FONT.put('Y', new int[][]{
                {1,0,0,0,1},
                {0,1,0,1,0},
                {0,0,1,0,0},
                {0,0,1,0,0},
                {0,0,1,0,0}
        });

        // ===== Z =====
        FONT.put('Z', new int[][]{
                {1,1,1,1,1},
                {0,0,0,1,0},
                {0,0,1,0,0},
                {0,1,0,0,0},
                {1,1,1,1,1}
        });

        // ===== מספרים =====

        FONT.put('0', new int[][]{
                {0,1,1,1,0},
                {1,0,0,0,1},
                {1,0,0,1,1},
                {1,0,1,0,1},
                {0,1,1,1,0}
        });

        FONT.put('1', new int[][]{
                {0,1,0},
                {1,1,0},
                {0,1,0},
                {0,1,0},
                {1,1,1}
        });

        FONT.put('2', new int[][]{
                {1,1,1},
                {0,0,1},
                {1,1,1},
                {1,0,0},
                {1,1,1}
        });

        FONT.put('3', new int[][]{
                {1,1,1},
                {0,0,1},
                {0,1,1},
                {0,0,1},
                {1,1,1}
        });

        FONT.put('4', new int[][]{
                {1,0,1},
                {1,0,1},
                {1,1,1},
                {0,0,1},
                {0,0,1}
        });

        FONT.put('5', new int[][]{
                {1,1,1},
                {1,0,0},
                {1,1,1},
                {0,0,1},
                {1,1,1}
        });

        FONT.put('6', new int[][]{
                {1,1,1},
                {1,0,0},
                {1,1,1},
                {1,0,1},
                {1,1,1}
        });

        FONT.put('7', new int[][]{
                {1,1,1},
                {0,0,1},
                {0,1,0},
                {1,0,0},
                {1,0,0}
        });

        FONT.put('8', new int[][]{
                {1,1,1},
                {1,0,1},
                {1,1,1},
                {1,0,1},
                {1,1,1}
        });

        FONT.put('9', new int[][]{
                {1,1,1},
                {1,0,1},
                {1,1,1},
                {0,0,1},
                {1,1,1}
        });

        // ===== תווים נוספים =====
        FONT.put('-', new int[][]{
                {0,0,0},
                {1,1,1},
                {0,0,0}
        });

        FONT.put(' ', new int[][]{
                {0},
                {0},
                {0},
                {0},
                {0}
        });
    }

    // ===== ציור תו בודד =====
    private static void drawChar(DrawSurface d, int x, int y, char c, int scale, Color color) {

        int[][] data = FONT.get(Character.toUpperCase(c));
        if (data == null) return;

        d.setColor(color);

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                if (data[row][col] == 1) {
                    d.fillRectangle(
                            x + col * scale,
                            y + row * scale,
                            scale,
                            scale
                    );
                }
            }
        }
    }

    // ===== ציור מחרוזת =====
    public static void drawText(DrawSurface d, int x, int y, String text, int scale, Color color) {

        int cursor = x;

        for (char c : text.toCharArray()) {

            int[][] letter = FONT.get(Character.toUpperCase(c));
            if (letter == null) {
                cursor += 4 * scale; // רווח
                continue;
            }

            drawChar(d, cursor, y, c, scale, color);

            cursor += (letter[0].length + 1) * scale;
        }
    }
    public static int widthOf(String text, int scale) {
        int width = 0;

        for (char c : text.toCharArray()) {
            int[][] matrix = FONT.get(Character.toUpperCase(c));
            if (matrix == null) {
                width += scale * 4; // רווח
            } else {
                width += (matrix[0].length + 1) * scale; // רוחב אות + רווח משתמש
            }
        }

        return width;
    }

}
