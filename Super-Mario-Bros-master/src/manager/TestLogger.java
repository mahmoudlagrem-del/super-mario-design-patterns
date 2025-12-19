package manager;

public class TestLogger {
    public static void main(String[] args) {
        GameLogger.log("=== Game started ===");
        GameLogger.log("Player pressed JUMP");
        GameLogger.log("Game Over triggered");

        System.out.println("Logs written! Check the logs/game.log file.");
    }
}
