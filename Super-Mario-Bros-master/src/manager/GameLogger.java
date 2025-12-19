package manager;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameLogger {

    private static final String LOG_DIR =
            System.getProperty("user.dir") + File.separator + "logs";
    private static final String LOG_FILE =
            LOG_DIR + File.separator + "game.log";

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void log(String message) {
        try {
            File dir = new File(LOG_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String timestamp = LocalDateTime.now().format(formatter);
            FileWriter writer = new FileWriter(LOG_FILE, true);
            writer.write("[" + timestamp + "] " + message + "\n");
            writer.close();

        } catch (IOException e) {
            System.out.println("Logging error: " + e.getMessage());
        }
    }
}