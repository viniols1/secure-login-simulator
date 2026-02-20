package util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SecurityLogger {

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static final String LOG_FILE = "security.log";

    public static void log(String message) {

        String timestamp = LocalDateTime.now().format(formatter);
        String formattedMessage = "[SECURITY LOG] " + timestamp + " - " + message;

        // Exibe no console
        System.out.println(formattedMessage);

        // Grava no arquivo
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            writer.println(formattedMessage);
        } catch (IOException e) {
            System.out.println("Erro ao escrever no arquivo de log.");
        }
    }
}