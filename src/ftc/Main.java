package ftc;

import java.io.IOException;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        // Normally the terminal waits for Enter before sending input to Java.
        // Switch it to "raw" mode so we get each key as soon as it is pressed.
        setTerminalRaw(true);

        // Make sure the terminal goes back to normal even if we exit with Ctrl+C.
        Runtime.getRuntime().addShutdownHook(new Thread(() -> setTerminalRawQuietly(false)));

        System.out.println("Press any key (press 'q' to quit).");

        InputStream in = System.in;
        while (true) {
            int key = in.read();
            if (key == -1 || key == 'q') {
                break;
            }

            // Arrow keys arrive as three bytes: ESC [ A/B/C/D
            if (key == 27 && in.available() >= 2 && in.read() == '[') {
                String arrow = switch (in.read()) {
                    case 'A' -> "Up Arrow";
                    case 'B' -> "Down Arrow";
                    case 'C' -> "Right Arrow";
                    case 'D' -> "Left Arrow";
                    default -> "Unknown special key";
                };
                System.out.println("You pressed: " + arrow);
                continue;
            }

            System.out.println("You pressed: " + describe(key));
        }

        System.out.println("Exiting...");
    }

    private static String describe(int key) {
        return switch (key) {
            case 10, 13 -> "Enter";
            case 32 -> "Space";
            case 9 -> "Tab";
            case 27 -> "Escape";
            case 127, 8 -> "Backspace";
            default -> key < 32
                    ? "Ctrl+" + (char) (key + 64)
                    : "'" + (char) key + "'";
        };
    }

    private static void setTerminalRaw(boolean raw) throws IOException, InterruptedException {
        // -icanon: don't wait for Enter. -echo: don't print the key ourselves (we print it).
        String mode = raw ? "-icanon -echo min 1" : "icanon echo";
        new ProcessBuilder("sh", "-c", "stty " + mode + " < /dev/tty")
                .inheritIO()
                .start()
                .waitFor();
    }

    private static void setTerminalRawQuietly(boolean raw) {
        try {
            setTerminalRaw(raw);
        } catch (Exception ignored) {
            // Nothing useful to do if restoring the terminal fails while exiting.
        }
    }
}
