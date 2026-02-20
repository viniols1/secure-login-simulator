package service;

import model.User;
import util.PasswordUtil;
import util.SecurityLogger;

public class LoginService {

    public boolean login(User user, String passwordAttempt, String ipAddress) {

        if (user.isBlocked()) {
            System.out.println("Conta bloqueada. Entre em contato com o administrador.");
            SecurityLogger.log("Tentativa de login em conta bloqueada | Usuário: "
                    + user.getUsername() + " | IP: " + ipAddress);
            return false;
        }

        if (PasswordUtil.matches(passwordAttempt, user.getHashedPassword())) {
            System.out.println("Login realizado com sucesso.");
            SecurityLogger.log("Login bem-sucedido | Usuário: "
                    + user.getUsername() + " | IP: " + ipAddress);
            user.resetFailedAttempts();
            return true;
        } else {
            user.increaseFailedAttempts();

            SecurityLogger.log("Tentativa inválida | Usuário: "
                    + user.getUsername() + " | IP: " + ipAddress);

            System.out.println("Senha incorreta. Tentativas restantes: "
                    + (3 - user.getFailedAttempts()));

            if (user.isBlocked()) {
                System.out.println("Conta bloqueada por múltiplas tentativas inválidas.");
                SecurityLogger.log("Usuário bloqueado por excesso de tentativas | Usuário: "
                        + user.getUsername() + " | IP: " + ipAddress);
            }

            return false;
        }
    }
}