import java.util.Random;

public class ColorTextAnimator {
    // ANSI color codes
    static final String[] COLORS = {
        "\u001B[31m", // Red
        "\u001B[32m", // Green
        "\u001B[33m", // Yellow
        "\u001B[34m", // Blue
        "\u001B[35m", // Magenta
        "\u001B[36m", // Cyan
        "\u001B[37m"  // White
    };
    static final String RESET = "\u001B[0m";

    public static void main(String[] args) throws InterruptedException {
        String message = "🔥 Welcome to Java Text Animator 🔥";
        Random rand = new Random();

        while (true) {
            StringBuilder animated = new StringBuilder();
            for (char c : message.toCharArray()) {
                String color = COLORS[rand.nextInt(COLORS.length)];
                animated.append(color).append(c);
            }
            System.out.print("\r" + animated + RESET);
            Thread.sleep(200); // animation speed
        }
    }
}
