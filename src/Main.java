import model.User;
import service.LoginService;
import util.PasswordUtil;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Criando usuário com senha criptografada
        String username = "admin";
        String rawPassword = "123456";
        String hashedPassword = PasswordUtil.hashPassword(rawPassword);

        User user = new User(username, hashedPassword);
        LoginService loginService = new LoginService();

        System.out.println("=== Secure Login Simulator ===");

        while (!user.isBlocked()) {

            // Simulando IP aleatório
            String ipAddress = generateRandomIP(random);

            System.out.print("Digite o usuário: ");
            String inputUser = scanner.nextLine();

            System.out.print("Digite a senha: ");
            String inputPassword = scanner.nextLine();

            if (!inputUser.equals(user.getUsername())) {
                System.out.println("Usuário inexistente.");
                continue;
            }

            boolean success = loginService.login(user, inputPassword, ipAddress);

            if (success) {
                break;
            }

            System.out.println();
        }

        System.out.println("Encerrando sistema.");
        scanner.close();
    }

    private static String generateRandomIP(Random random) {
        return random.nextInt(256) + "." +
                random.nextInt(256) + "." +
                random.nextInt(256) + "." +
                random.nextInt(256);
    }
}